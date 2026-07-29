package org.airtribe.LearnerManagementSystemBelC21.repository;

import org.airtribe.LearnerManagementSystemBelC21.entity.Learner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

// simple jpa repository
@Repository
public interface LearnerRepository extends JpaRepository<Learner, Long> {
  public Learner findByLearnerName(String learnerName);

  @Query("SELECT l from Learner l where l.learnerName=?1")
  public Learner findLearnerByLearnerName(String learnerName);

  @NativeQuery("Select * from learner where learnerName = ?")
  public Learner findCustomQueryLearner(String learnerName);
}




// INSERT INTO LEARNER
// INSERT INTO COHORT