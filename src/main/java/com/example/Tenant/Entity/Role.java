package com.example.Tenant.Entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long role_id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant_id;


}
