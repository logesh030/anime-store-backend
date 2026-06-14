package anime_store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import anime_store.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);

}
