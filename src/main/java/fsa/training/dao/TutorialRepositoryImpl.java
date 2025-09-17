package fsa.training.dao;

import fsa.training.entity.Tutorial;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class TutorialRepositoryImpl implements TutorialDao {

    @PersistenceContext
    private EntityManager manager;

    @Override
    @Transactional
    public Optional<Tutorial> add(Tutorial entity) {
        manager.persist(entity);
        return Optional.of(entity);
    }

    @Override
    @Transactional
    public Optional<Tutorial> save(Tutorial entity) {
        manager.merge(entity);
        return Optional.of(entity);
    }

    @Override
    @Transactional
    public Boolean delete(Long id) {
        Query q = manager.createNamedQuery("Tutorial.deleteById");
        q.setParameter("id", id);
        return q.executeUpdate() > 0;
    }

    @Override
    public List<Tutorial> findAll() {
        TypedQuery<Tutorial> query = manager.createNamedQuery("Tutorial.findAll", Tutorial.class);
        return query.getResultList();
    }

    @Override
    public Optional<Tutorial> findById(Long id) {
        TypedQuery<Tutorial> q = manager.createNamedQuery("Tutorial.findById", Tutorial.class);
        q.setParameter("id", id);
        return Optional.ofNullable(q.getSingleResult());
    }
}