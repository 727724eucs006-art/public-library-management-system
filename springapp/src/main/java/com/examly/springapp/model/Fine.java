package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Fine {

    @Id
    private Long fineId;

    private Double amount;

    @OneToOne
    private Borrow borrow;

    public Fine() {}

    public Long getFineId() {
        return fineId;
    }
    public void setFineId(Long fineId) {
        this.fineId = fineId;
    }
    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    public Borrow getBorrow() {
        return borrow;
    }
    public void setBorrow(Borrow borrow) {
        this.borrow = borrow;
    }
}
