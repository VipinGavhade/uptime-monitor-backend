package uptime_monitor.apl.dto;

import uptime_monitor.apl.Entity.ServiceTarget;

import java.time.LocalDateTime;

public class CheckResultDto
{
     private String serviceName; 

    private String status;

    private LocalDateTime checkedAt;

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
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

    public CheckResultDto() {
    }

    public CheckResultDto(String serviceName, String status, LocalDateTime checkedAt) {
        this.serviceName = serviceName;
        this.status = status;
        this.checkedAt = checkedAt;
    }
}
