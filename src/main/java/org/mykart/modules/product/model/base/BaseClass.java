package org.mykart.modules.product.model.base;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.util.Date;

@Entity
@MappedSuperclass
public abstract class BaseClass {
    @Id
    @GeneratedValue
    private Long id;

    private Date createdAt;
    private Date updatedAt;
}
