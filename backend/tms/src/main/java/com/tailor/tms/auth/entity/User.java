package com.tailor.tms.auth.entity;

import com.tailor.tms.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String username;

    private String email;

    private String password;

    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
}