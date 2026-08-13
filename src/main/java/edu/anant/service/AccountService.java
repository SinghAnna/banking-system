package edu.anant.service;

import edu.anant.dto.request.CreateAccountRequest;
import edu.anant.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);

    AccountResponse getMyAccount();


    List<AccountResponse> getMyAccounts();

    List<AccountResponse> getAllAccounts();

    void blockAccount(Long id);

    void activateAccount(Long id);

    void closeAccount(Long id);

}