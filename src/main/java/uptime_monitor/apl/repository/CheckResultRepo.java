package uptime_monitor.apl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uptime_monitor.apl.Entity.CheckResult;
@Repository
public interface CheckResultRepo extends JpaRepository<CheckResult,Integer> {


}
