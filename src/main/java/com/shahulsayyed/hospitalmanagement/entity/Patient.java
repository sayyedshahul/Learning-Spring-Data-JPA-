package com.shahulsayyed.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(
        uniqueConstraints = {//@UniqueConstraint(name = "unique_constraint_email", columnNames = {"email"}),
                            @UniqueConstraint(name = "unique_constraint_name_birthDate", columnNames = {"name", "birthDate"})},
        indexes = {
                @Index(name = "idx_birthdate", columnList = "birthDate")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=40)
    private String name;
    @ToString.Exclude
    private LocalDate birthDate;
    @Column(unique = true, nullable = false)
    private String email;
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroup  bloodGroup;
}
