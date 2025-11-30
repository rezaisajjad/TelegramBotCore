package sa.telegram.bot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sa.telegram.bot.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
