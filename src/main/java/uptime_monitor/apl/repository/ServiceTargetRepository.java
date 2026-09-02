package uptime_monitor.apl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uptime_monitor.apl.Entity.ServiceTarget;
@Repository
public interface ServiceTargetRepository extends JpaRepository<ServiceTarget,Integer> {

}
