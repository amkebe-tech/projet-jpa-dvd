import entities.ActorEntity;
import jakarta.persistence.*;
import java.util.List;

public class ListActeur {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
        EntityManager em = emf.createEntityManager();

        List<ActorEntity> acteurs = em
                .createQuery("SELECT a FROM ActorEntity a", ActorEntity.class)
                .getResultList();

        for (ActorEntity a : acteurs) {
            System.out.println(a.getActorId() + " - " + a.getFirstName() + " " + a.getLastName());
        }

        em.close();
        emf.close();
    }
}