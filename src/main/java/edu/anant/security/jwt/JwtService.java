package edu.anant.security.jwt;

import edu.anant.security.model.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    // ACCESS TOKEN


    public String generateAccessToken(CustomUserDetails userDetails) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("userId", userDetails.getUser().getId());

        claims.put(
                "fullName",
                userDetails.getUser().getFirstName()
                        + " "
                        + userDetails.getUser().getLastName()
        );

        claims.put(
                "role",
                userDetails.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority()
        );

        return generateToken(
                claims,
                userDetails.getUsername(),
                accessTokenExpiration
        );
    }

    public Long extractUserId(String token) {

        return extractClaim(
                token,
                claims -> claims.get("userId", Long.class)
        );
    }

    public String extractFullName(String token) {

        return extractClaim(
                token,
                claims -> claims.get("fullName", String.class)
        );
    }

    public String extractRole(String token) {

        return extractClaim(
                token,
                claims -> claims.get("role", String.class)
        );
    }


    // REFRESH TOKEN


    public String generateRefreshToken(CustomUserDetails userDetails) {

        return generateToken(
                new HashMap<>(),
                userDetails.getUsername(),
                refreshTokenExpiration
        );
    }

    // COMMON TOKEN GENERATOR


    private String generateToken(
            Map<String, Object> claims,
            String username,
            long expiration
    ) {

        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis() + expiration
                        )
                )
                .signWith(secretKey)
                .compact();
    }

    // EXTRACT USERNAME

    public String extractUsername(String token) {

        return extractClaim(token, Claims::getSubject);

    }

    // EXTRACT EXPIRATION

    public Date extractExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);

    }


    // EXTRACT CLAIM


    public <T> T extractClaim(
            String token,
            Function<Claims, T> resolver
    ) {

        Claims claims = Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return resolver.apply(claims);

    }

    // VALIDATE TOKEN

    public boolean isTokenValid(
            String token,
            CustomUserDetails userDetails
    ) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);

    }


    // TOKEN EXPIRED?


    public boolean isTokenExpired(String token) {

        return extractExpiration(token)
                .before(new Date());

    }


}