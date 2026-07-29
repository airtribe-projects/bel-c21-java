package org.airtribe.LearnerManagementSystemBelC21.controller;

import java.util.List;
import org.airtribe.LearnerManagementSystemBelC21.entity.Learner;
import org.airtribe.LearnerManagementSystemBelC21.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LearnerController {

  @Autowired
  private LearnerManagementService _learnerManagementService;

  // reflection -> Learner -> Learner
  // JSON -> HandlerAdapter -> Jackson
  // Exception handling _> checked & ubncehcked
  @PostMapping("/learners")
  public Learner createLearner(@RequestBody Learner learner) {
    return _learnerManagementService.createLearner(learner);
  }

//  @GetMapping("/learners")
//  public List<Learner> getAllLearners() {
//    return _learnerManagementService.fetchAllLearners();
//  }

  @GetMapping("/learners/{learnerId}")
  public Learner findLearnerById(@PathVariable Long learnerId) {
    return _learnerManagementService.findLearnerById(learnerId);
  }

  @GetMapping("/learners")
  public List<Learner> findLearnerByName(@RequestParam(required = false) String learnerName) {
    if (learnerName == null) {
      return _learnerManagementService.fetchAllLearners();
    }
    return List.of(_learnerManagementService.findByLearnerName(learnerName));
  }
}


// fetch all the learners
// fetch to learner specific -> name, email, id, phone
