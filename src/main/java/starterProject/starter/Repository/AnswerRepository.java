package starterProject.starter.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import starterProject.starter.Entity.Answer.AnswerEntity;

public interface AnswerRepository extends JpaRepository<AnswerEntity,Long> {

}
