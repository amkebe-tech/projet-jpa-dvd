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
public class SaleLine extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY) private Sale sale;
    @ManyToOne(fetch = FetchType.LAZY) private Film film;
    private int quantity;
    private BigDecimal unitPrice;
}