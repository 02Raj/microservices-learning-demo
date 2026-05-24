package com.eazybytes.accounts.constants;

public class AccountsConstants {

    private AccountsConstants() {}

    public static final String SAVINGS = "Savings";
    public static final String Address = "123 Main Street, New York";

    // 201 - CREATE
    public static final String STATUS_201 = "201";
    public static final String MESSAGE_201 = "Account created Successfully";

    // 200 - SUCCESS RESPONSE
    public static final String STATUS_200 = "200";
    public static final String MESSAGE_200 = "Request Processed Successfully";

    // 417 - UPDATE / DELETE FAILED
    public static final String STATUS_417 = "417";
    public static final String MESSAGE_417_UPDATE = "Update Operation Failed. Please try again.";
    public static final String MESSAGE_417_DELETE = "Delete Operation Failed. Please try again.";

    // 500 - SERVER ERROR
    public static final String STATUS_500 = "500";
    public static final String MESSAGE_500 = "An error occurred, Please try again or contact Dev Team";
}
