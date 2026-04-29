package com.example.Tenant.Entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tenant_db")
public class    TenantDatabaseConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant__id; //this is a foreign key;

    private String db_url;

    private String db_username;

    private String db_password;
}
