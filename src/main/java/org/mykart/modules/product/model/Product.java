package org.mykart.modules.product.model;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.mykart.modules.product.model.base.BaseClass;
import org.mykart.modules.product.model.enums.ProductSubType;
import org.mykart.modules.product.model.enums.ProductType;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
public class Product extends BaseClass {
    private String name;
    private String description;
    private Double price;
    private Integer quantity;

    private ProductType productType;
    private ProductSubType productSubType;
}
