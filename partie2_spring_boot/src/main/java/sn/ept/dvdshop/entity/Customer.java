package sn.ept.dvdshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Customer extends BaseEntity {
    private String firstName;
    private String lastName;
    @Column(unique = true) private String email;
    private String phone;
    private boolean active = true;
    @Embedded
    private Address address;
}