package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

/**
 * Service interface for handling account-related operations
 * such as creating, fetching, updating, and deleting accounts.
 */
public interface IAccountService {

    /**
     * Creates a new customer account.
     *
     * @param customerDto the customer details including account information
     *                    required for creating a new account
     */
    void createAccount(CustomerDto customerDto);

    /**
     * Fetches customer account details using the mobile number.
     *
     * @param mobileNumber the mobile number used to look up the customer account
     * @return the customer details along with account information
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     * Updates an existing customer account.
     *
     * @param customerDto the updated customer and account information
     * @return true if the account was successfully updated, false otherwise
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     * Deletes a customer account based on mobile number.
     *
     * @param mobileNumber the mobile number associated with the account to delete
     * @return true if the account was successfully deleted, false otherwise
     */
    boolean deleteAccount(String mobileNumber);
}
