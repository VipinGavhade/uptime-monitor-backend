package uptime_monitor.apl.dto;

public class UptimeDto {
    private  String serviceName;

    private double uptimePercentage;

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getUptimePercentage() {
        return uptimePercentage;
    }

    public void setUptimePercentage(double uptimePercentage) {
        this.uptimePercentage = uptimePercentage;
    }

    public UptimeDto(String serviceName, double uptimePercentage) {
        this.serviceName = serviceName;
        this.uptimePercentage = uptimePercentage;
    }
}
