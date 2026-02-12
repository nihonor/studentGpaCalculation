package com.niyita.studentApi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.UuidGenerator;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@NoArgsConstructor
@Setter
@Getter
@Table
public class Student {
    @Id
    @JsonIgnore
    @GeneratedValue
    @UuidGenerator
    @Column(name = "student_id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "stud_name",nullable = false)
    private String name;

    @Column(name = "email",nullable = false)
    @NotNull
    private String email;

    @Enumerated(EnumType.STRING)
    private StudentStatus status=StudentStatus.ACTIVE;

    @Column(name="created_At",updatable = false)
    private LocalDateTime createdAt=LocalDateTime.now();

    @Column(name = "updated_At")
    private LocalDateTime updatedAt=LocalDateTime.now();
}
