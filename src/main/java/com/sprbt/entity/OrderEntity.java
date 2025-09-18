package com.sprbt.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders", schema = "sprbt")
public class OrderEntity extends BaseEntity {

    @Column(unique = true)
    private String orderNumber;
    private Long customerId;
    private Double totalAmount;

    @OneToOne(mappedBy = "order")
    @JsonIgnore
    private ProductEntity productEntity;
}
