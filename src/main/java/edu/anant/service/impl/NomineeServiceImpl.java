package edu.anant.service.impl;

import edu.anant.dto.request.AddNomineeRequest;
import edu.anant.dto.response.NomineeResponse;
import edu.anant.entity.Account;
import edu.anant.entity.Nominee;
import edu.anant.enums.AccountStatus;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.NomineeMapper;
import edu.anant.repository.AccountRepository;
import edu.anant.repository.NomineeRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.NomineeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NomineeServiceImpl implements NomineeService {

    private final NomineeRepository nomineeRepository;

    private final AccountRepository accountRepository;

    private final NomineeMapper nomineeMapper;

    private final CurrentUserService currentUserService;

    @Override
    @Transactional
    public NomineeResponse addNominee(
            AddNomineeRequest request
    ) {

        Long userId = currentUserService.getUserId();

        Account account = accountRepository
                .findByIdAndUserId(
                        request.getAccountId(),
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found"
                        ));

        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Account is not active"
            );
        }

        if (Boolean.TRUE.equals(request.getPrimaryNominee())
                && nomineeRepository
                .existsByAccountIdAndPrimaryNomineeTrue(
                        account.getId()
                )) {

            throw new IllegalArgumentException(
                    "Primary nominee already exists"
            );
        }

        Nominee nominee = Nominee.builder()
                .fullName(request.getFullName())
                .dateOfBirth(request.getDateOfBirth())
                .relationship(request.getRelationship())
                .mobileNumber(request.getMobileNumber())
                .address(request.getAddress())
                .primaryNominee(request.getPrimaryNominee())
                .account(account)
                .build();

        nominee = nomineeRepository.save(nominee);

        return nomineeMapper.toResponse(nominee);
    }

    @Override
    public List<NomineeResponse> getMyNominees() {

        Long userId = currentUserService.getUserId();

        return nomineeRepository
                .findByAccountUserId(userId)
                .stream()
                .map(nomineeMapper::toResponse)
                .toList();
    }

    @Override
    public NomineeResponse getNominee(
            Long nomineeId
    ) {

        Long userId = currentUserService.getUserId();

        Nominee nominee = nomineeRepository
                .findByIdAndAccountUserId(
                        nomineeId,
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Nominee not found"
                        ));

        return nomineeMapper.toResponse(nominee);
    }

    @Override
    @Transactional
    public void deleteNominee(
            Long nomineeId
    ) {

        Long userId = currentUserService.getUserId();

        Nominee nominee = nomineeRepository
                .findByIdAndAccountUserId(
                        nomineeId,
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Nominee not found"
                        ));

        nomineeRepository.delete(nominee);
    }

    @Override
    @Transactional
    public void makePrimaryNominee(
            Long nomineeId
    ) {

        Long userId = currentUserService.getUserId();

        Nominee nominee = nomineeRepository
                .findByIdAndAccountUserId(
                        nomineeId,
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Nominee not found"
                        ));

        nominee.setPrimaryNominee(true);

        nomineeRepository.save(nominee);
    }
}