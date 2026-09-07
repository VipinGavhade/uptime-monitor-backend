package uptime_monitor.apl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uptime_monitor.apl.Entity.UserCred;

import java.util.Optional;

public interface UserCredRepo extends JpaRepository<UserCred,Integer> {
    Optional<UserCred> findByEmail(String email);
}
