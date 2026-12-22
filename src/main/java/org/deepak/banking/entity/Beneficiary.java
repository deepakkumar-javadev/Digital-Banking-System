package org.deepak.banking.entity;

import javax.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
@Entity
@Table(name = "beneficiaries",
        uniqueConstraints = @UniqueConstraint(columnNames = {"customer_id", "beneficiaryAccountNumber"}),
        indexes = @Index(name = "idx_beneficiary_customer_id", columnList = "customer_id"))
@Getter
@Setter
@NoArgsConstructor
public class Beneficiary {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String beneficiaryName;

    @Column(nullable = false, length = 20)
    private String beneficiaryAccountNumber;

    @CreationTimestamp
    @Column(updatable =false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

}
