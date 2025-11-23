package sa.telgram.bot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sa.telgram.bot.model.Status;

@Repository
public interface StatusRepository extends JpaRepository<Status, String> {

}
