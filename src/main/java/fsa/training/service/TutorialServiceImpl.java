package fsa.training.service;

import fsa.training.dao.TutorialDao;
import fsa.training.entity.Tutorial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TutorialServiceImpl implements TutorialService {

    private TutorialDao tutorialDao;
    @Autowired
    public TutorialServiceImpl(TutorialDao tutorialDao) {
        this.tutorialDao = tutorialDao;
    }

    @Override
    public Optional<Tutorial> add(Tutorial tutorial) {
        return tutorialDao.add(tutorial);
    }
    @Override
    public Optional<Tutorial> save(Tutorial tutorial) {
        return tutorialDao.save(tutorial);
    }

    @Override
    public Boolean delete(Long id) {
        return tutorialDao.delete(id);
    }

    @Override
    public List<Tutorial> findAll() {
        return tutorialDao.findAll();
    }

    @Override
    public Optional<Tutorial> findById(Long id) {
        return tutorialDao.findById(id);
    }
}
