package com.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountResponse {

    private Long id;
    private String owner;
    private Double balance;
    private String number;
}
