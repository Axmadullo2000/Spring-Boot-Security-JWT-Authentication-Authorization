package com.web.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    private String number;

    @OneToOne(mappedBy = "passport") /// inverse side
    private Account account;

    public Passport(String number) {
        this.number = number;
    }
}
