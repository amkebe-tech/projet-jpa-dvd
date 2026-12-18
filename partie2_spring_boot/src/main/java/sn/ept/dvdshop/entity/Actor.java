package sn.ept.dvdshop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Actor extends BaseEntity {
    private String firstName;
    private String lastName;
    @ManyToMany(mappedBy = "actors") private Set<Film> films = new HashSet<>();
}
