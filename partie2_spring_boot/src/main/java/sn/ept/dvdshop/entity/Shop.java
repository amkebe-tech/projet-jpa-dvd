package sn.ept.dvdshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Shop extends BaseEntity {
    @Column(nullable = false) private String name;
    private String phone;
    @Embedded
    private Address address;
    @OneToMany(mappedBy = "shop") private List<Employee> employees = new ArrayList<>();
}
