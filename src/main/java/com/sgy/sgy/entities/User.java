package com.sgy.sgy.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity(name="user")
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    private String userId;
    @Column(name = "user_name", nullable = false)
    private  String name;
    private Integer age;
    @Column(name = "password", nullable = false)
    private String password;
    private String profilePicture;

    // information
    private boolean enabled;
    private boolean phoneVerified;
    private boolean emailVerified;

    // provider information
    private Providers provider = Providers.SELF;
    private String providerId;


}
