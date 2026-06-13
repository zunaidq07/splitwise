package com.scaler.splitwise.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Entity
@Getter
@Setter
public class Expense extends BaseModel{
    private String description;
    private double amount;

    @ManyToOne
    private User createdBy;

    @OneToMany(mappedBy = "expense")
    private List<ExpenseUser> expenseUsers;

    @ManyToOne
    private Group group;
}

/*
    1            1   (1 expense can be created by one user)
    Expense  -  User -> M:1
    M        -  1    (1 user can create multiple expense)

    1          M
    Expense - ExpenseUser - > 1:M
    1         1
*/
