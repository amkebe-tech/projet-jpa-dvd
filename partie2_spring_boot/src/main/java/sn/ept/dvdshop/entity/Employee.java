package sn.ept.dvdshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Employee extends BaseEntity {
    private String firstName;
    private String lastName;
    @Column(unique = true) private String email;
    private String passwordHash;
    @Enumerated(EnumType.STRING) private Role role; // ADMIN, MANAGER, SELLER
    @ManyToOne(fetch = FetchType.LAZY) private Shop shop;
}
