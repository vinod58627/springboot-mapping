package com.sprbt.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users", schema = "sprbt")
public class UserEntity {
    @Id
    @GeneratedValue
    private Integer id;

    private String name;

    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private long mobile;

    private int age;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_userId", referencedColumnName = "id")
    private AddressEntity addressEntity;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<ProductEntity> products = new ArrayList<>();

}
