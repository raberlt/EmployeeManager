package fsa.training.dao;

import fsa.training.entity.Tutorial;

import java.util.List;
import java.util.Optional;

public interface TutorialDao {
    Optional<Tutorial> add(Tutorial tutorial);
    Optional<Tutorial> save(Tutorial tutorial);
    Boolean delete(Long id);
    List<Tutorial> findAll();
    Optional<Tutorial> findById(Long id);
}
