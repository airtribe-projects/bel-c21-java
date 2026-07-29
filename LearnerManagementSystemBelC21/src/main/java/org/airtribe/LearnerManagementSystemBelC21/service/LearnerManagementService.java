package org.airtribe.LearnerManagementSystemBelC21.service;

import java.util.List;
import org.airtribe.LearnerManagementSystemBelC21.entity.Learner;
import org.airtribe.LearnerManagementSystemBelC21.repository.LearnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class LearnerManagementService {

  // programming
  @Autowired
  private LearnerRepository _learnerRepository;

  public String executeHelloWorld() {
    return "Hello, World!";
  }

  // Assume learner object is valid
  public Learner createLearner(Learner learner) {
    return _learnerRepository.save(learner);
  }

  public List<Learner> fetchAllLearners() {
    return _learnerRepository.findAll();
  }

  public Learner findLearnerById(Long learnerId) {
    return _learnerRepository.findById(learnerId).get();
  }

  // JPQL
  public Learner findByLearnerName(String learnerName) {
    return _learnerRepository.findByLearnerName(learnerName);
  }
}
