package fsa.training.service;

import fsa.training.entity.Tutorial;

import java.util.List;
import java.util.Optional;

public interface TutorialService {
    Optional<Tutorial> save(Tutorial tutorial);
    Optional<Tutorial> add(Tutorial tutorial);
    Boolean delete(Long id);
    List<Tutorial> findAll();
    Optional<Tutorial> findById(Long id);
}
