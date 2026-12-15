package uptime_monitor.apl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uptime_monitor.apl.Entity.CheckResult;

import java.util.List;

@Repository
public interface CheckResultRepo extends JpaRepository<CheckResult,Integer> {

    List<CheckResult> findByServiceTarget_Id(Integer serviceTargetId);
}
