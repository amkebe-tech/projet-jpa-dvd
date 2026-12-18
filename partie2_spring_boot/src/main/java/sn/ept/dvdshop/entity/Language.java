package sn.ept.dvdshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Language extends BaseEntity {
    @Column(unique = true) private String name;
}