package com.lionel.library_management_v1.entity;

import com.lionel.library_management_v1.enumns.DepositType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

@Entity
@Table(name = "deposits")
public class Deposit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

//    @Column(name = "user_id")
    @NotNull(message = "Enter valid user id")
//    @Min(value = 0, message = "ID should be above 0")
    @ManyToOne() // by default, it will follow eager loading
    @JoinColumn(name = "user_id")
    private User userId;

    @Column(name = "deposited_amount")
    @Min(value = 0,message = "Amount should be greater than 0")
    private BigDecimal deposited_amount;

    @Column(name = "deposited_date")
    @NotNull(message = "Enter valid deposit date")
    private Date depositedDate;

    @Column(name = "deposited_type")
    @NotNull(message = "Enter valid deposit type")
    private DepositType depositType;

//    @OneToMany(fetch = FetchType.LAZY)
//    @JoinColumn(name = "reverses_deposit_id")
//    private Deposit reversesDepositId;

    @Column(name = "reason")
    @NotBlank(message = "Enter Valid Reason")
    private String reason;

    @Column(name = "created_at")
    @NotNull(message = "Enter valid Created_at")
    private Instant createdAt;

    @NotNull(message = "Enter valid created_by")
    @ManyToOne()
    @JoinColumn(name = "created_by")
    private User createdBy;


}
