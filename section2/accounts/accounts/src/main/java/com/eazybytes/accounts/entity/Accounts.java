package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Accounts extends BaseEntity {

    @Column(name="customer_id")
    private Long customerId;

    @Id
    @Column(name = "account_number")
    private Long accountNumber;

    @Column(name= "account_type")
    private String accountType;

    @Column(name="mobile_number")
    private String mobileNumber;

    @Column(name="branch_address")
    private String branchAddress;

    private LocalDateTime createdAt;
    private String createdBy;
}
