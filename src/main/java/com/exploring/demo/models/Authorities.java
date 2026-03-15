package com.exploring.demo.models;

import com.exploring.demo.models.compositKey.AuthoritiesId;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@IdClass(AuthoritiesId.class)
@Getter
@Setter
public class Authorities {
    @Id
    @JoinColumn(name = "user_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private User userId;

    @Id
    @Column(length = 50, nullable = false)
    private String authority;
}