package sn.ept.dvdshop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Inventory extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY) private Film film;
    @ManyToOne(fetch = FetchType.LAZY) private Shop shop;
    private int quantity;
    private BigDecimal salePrice;
    private BigDecimal rentalPrice;
}