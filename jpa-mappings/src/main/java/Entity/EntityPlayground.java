package Entity;

import javax.persistence.*;

public class EntityPlayground {

    public static void main(String[] args) {

        // Create factory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("test");
        // create manager
        EntityManager em = emf.createEntityManager();

        // Persist a character named Goku and a character named Vegeta
        try {
            Character goku = new Character("Goku", "DBZ", "Playful", "Main character");
            Character vegeta = new Character("Vegeta", "DBZ", "Serious", "Main character");
            em.getTransaction().begin();
            em.persist(goku);
            em.persist(vegeta);
            em.getTransaction().commit();
        } catch (RollbackException ex) {
            em.getTransaction().rollback();
        } finally {
            if (em != null) {
                em.close();
                emf.close();
            }
        }
    }
}
