package com.sprbt.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "address", schema = "sprbt")
public class AddressEntity {
    @Id
    @GeneratedValue
    private Integer id;

    private String address;

    private String location_name;

    @OneToOne(mappedBy = "addressEntity")
    @JsonIgnore
    private UserEntity userEntity;
}
