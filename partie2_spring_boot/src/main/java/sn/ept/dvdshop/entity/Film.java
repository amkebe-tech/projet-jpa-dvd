package sn.ept.dvdshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Film extends BaseEntity {
    @Column(nullable = false) private String title;
    @Column(columnDefinition = "TEXT") private String description;
    private Integer releaseYear;
    private Integer length;
    @Enumerated(EnumType.STRING) private Rating rating; // G, PG, PG_13, R, NC_17
    @ManyToOne(fetch = FetchType.LAZY) private Language language;
    @ManyToMany @JoinTable(name = "film_actor",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors = new HashSet<>();
    @ManyToMany @JoinTable(name = "film_category",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id"))
    private Set<Category> categories = new HashSet<>();
}
