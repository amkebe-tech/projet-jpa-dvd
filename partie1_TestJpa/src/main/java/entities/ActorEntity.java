package entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "actor")
public class ActorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "actor_id")
    private int actorId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "last_update")
    private Timestamp lastUpdate;

    public int getActorId() { return actorId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Timestamp getLastUpdate() { return lastUpdate; }
}