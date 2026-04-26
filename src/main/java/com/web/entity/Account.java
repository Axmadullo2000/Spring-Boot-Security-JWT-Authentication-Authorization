package com.web.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    private String owner;
    private Double balance;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Order> orders = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "passport_id") /// FK LIVES HERE
    private Passport passport;

    public Account(String owner, Double balance, Passport passport) {
        this.owner = owner;
        this.balance = balance;
        this.passport = passport;
    }

    public Account(Long id, String owner, Double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public void addOrder(Order order) {
        orders.add(order);
        order.setAccount(this);
    }

    public void removeOrder(Order order) {
        orders.remove(order);
        order.setAccount(null);
    }
}
