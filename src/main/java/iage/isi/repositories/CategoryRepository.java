package sn.iage.isi.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import sn.iage.isi.entities.Category;

public class CategoryRepository {
    EntityManager em = JpaUtil.getEntityManager();

    public Category create(Category category) {
        EntityTransaction tx = em.getTransaction();
        Category c = new Category();
        c.setName(category.getName());
        c.setState(Boolean.TRUE);
        c.setUserCreated("Rokhaya");
        c.setUserUpdated("Thiané");
        try {
            tx.begin();      //Debut de transaction
            em.persist(c);
            tx.commit();     //Validation de transaction
        }catch(Exception e) {
            tx.rollback();   //Annulation de la transaction
        }
        return c;
    }
}
