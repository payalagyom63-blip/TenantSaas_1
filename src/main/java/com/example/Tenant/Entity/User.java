package com.example.Tenant.Entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "user")

//Field	Type
//id (PK)	Long
//name	String
//email	String
//password	String
//role_id (FK)	Long
public class User{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long user_id;

    private String name;

    private String email;

    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role_id; //foreign key

    @ManyToOne
    @JoinColumn(name= "tenant_id")
    private Tenant tenant_id;

}
