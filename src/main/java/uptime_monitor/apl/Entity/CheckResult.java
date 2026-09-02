package uptime_monitor.apl.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;


@Entity
public class CheckResult {
    @Id
    @GeneratedValue
    private Integer id;



    private String status;

    private LocalDateTime checkedAt;
    @ManyToOne
    private ServiceTarget serviceTarget;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public void setCheckedAt(LocalDateTime checkedAt) {
        this.checkedAt = checkedAt;
    }

    public ServiceTarget getServiceTarget() {
        return serviceTarget;
    }

    public void setServiceTarget(ServiceTarget serviceTarget) {
        this.serviceTarget = serviceTarget;
    }

    public CheckResult() {
    }

    public CheckResult( String status, LocalDateTime checkedAt, ServiceTarget serviceTarget) {
        this.status = status;
        this.checkedAt = checkedAt;
        this.serviceTarget = serviceTarget;
    }
}
