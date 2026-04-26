package com.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountRequest {
    @NotBlank(message = "Owner is mandatory")
    private String owner;

    @NotBlank(message = "Balance is mandatory")
    private Double balance;

    private String number;

}
