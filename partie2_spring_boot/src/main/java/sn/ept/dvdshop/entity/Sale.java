package sn.ept.dvdshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Sale extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY) private Customer customer;
    @ManyToOne(fetch = FetchType.LAZY) private Employee employee;
    @ManyToOne(fetch = FetchType.LAZY) private Shop shop;
    private BigDecimal totalAmount;
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    private List<SaleLine> lines = new ArrayList<>();
}
