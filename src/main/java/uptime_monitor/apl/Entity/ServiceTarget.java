package uptime_monitor.apl.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ServiceTarget {


    @Id
    @GeneratedValue
    private Integer id;
    private String name;



    private String url;


    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

   public void setUrl(String url) {
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }

   public String getUrl() {
        return url;
    }

    public ServiceTarget() {
    }

    public ServiceTarget(String name , String url) {
        this.name = name;
       this.url = url;
    }
}
