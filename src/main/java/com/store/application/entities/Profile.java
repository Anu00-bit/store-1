package com.store.application.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private  Long id;

    @Column(name="user_id")
    private String user_id;

    @Column(name="bio")
    private String bio;

    @Column(name="phone_number")
    private String phone_number;

    @Column(name="date_of_birth")
    private LocalDate date_of_birth;

    @Column(name="loyalty_points")
    private int loyalty_points;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="id")
    @MapsId
    private User user;
}
