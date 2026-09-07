package uptime_monitor.apl.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class UserCred {
@GeneratedValue
@Id
    private Integer iD;

    private String name;

    private String email;

    private String password;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserCred() {
    }

    public UserCred(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
}
