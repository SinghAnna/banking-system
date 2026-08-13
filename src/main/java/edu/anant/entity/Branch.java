package edu.anant.entity;

import edu.anant.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "branches",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "ifscCode")
        }
)
public class Branch extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String branchName;

    @Column(nullable = false, length = 20, unique = true)
    private String ifscCode;

    @Column(nullable = false, length = 100)
    private String bankName;

//    @Column(nullable = false, length = 100)
//    private String city;
//
//    @Column(nullable = false, length = 100)
//    private String state;
//
//    @Column(nullable = false, length = 100)
//    private String country;

    @Column(nullable = false, length = 15)
    private String phoneNumber;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;

    @OneToMany(
            mappedBy = "branch",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<Account> accounts = new ArrayList<>();

    @OneToOne(
            mappedBy = "branch",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private BranchAddress address;

}