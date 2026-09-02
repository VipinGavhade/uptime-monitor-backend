package uptime_monitor.apl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


import org.springframework.web.servlet.HandlerAdapter;
import uptime_monitor.apl.Entity.CheckResult;
import uptime_monitor.apl.Entity.ServiceTarget;
import uptime_monitor.apl.dto.CheckResultDto;
import uptime_monitor.apl.dto.UptimeDto;
import uptime_monitor.apl.repository.CheckResultRepo;
import uptime_monitor.apl.repository.ServiceTargetRepository;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(
        origins = {
                "http://localhost:5173",
                "https://uptime-monitor-frontend-rho.vercel.app"
        },
        allowCredentials = "true"
)
public class ServiceTargetController {

    @Autowired
    public ServiceTargetRepository repository;

    @Autowired
    public CheckResultRepo resultRepo;


    @GetMapping("/add-test")
    public String addTestData(){

        ServiceTarget target = new ServiceTarget("Google","https://google.com");
        repository.save(target);
        return "Saved successfully";

    }



    @GetMapping("/all-service")
    public List<ServiceTarget> findAllData(){

       return repository.findAll();


    }

    @Scheduled(fixedRate = 60000)
    public void performHealthChecks() {


        List<ServiceTarget> services = repository.findAll();


        for (ServiceTarget service : services) {

            String url = service.getUrl();
            try {
                restTemplate.getForEntity(url, String.class);

                CheckResult checkResult = new CheckResult("UP", LocalDateTime.now(), service);
                resultRepo.save(checkResult);


            } catch (Exception e) {

                CheckResult checkResult = new CheckResult("Down", LocalDateTime.now(), service);
                resultRepo.save(checkResult);
            }
        }
    }



    @GetMapping("/history")
   public List<CheckResultDto> results()
    {
      List<CheckResult> checkResults = resultRepo.findAll();
      List<CheckResultDto> result = new ArrayList<>();
      for(CheckResult res : checkResults)
      {
           CheckResultDto dto = new CheckResultDto(res.getServiceTarget().getName(),res.getStatus(),res.getCheckedAt());
           result.add(dto);

      }
       return result;

    }
    @GetMapping("/uptime")                // I am made this endpoint 2/09/26
    public List<UptimeDto> uptime(){
        List<CheckResult> result = resultRepo.findAll();
        List<UptimeDto> upTimeList = new ArrayList<>();
        Map<String,List<CheckResult>> grouped = new HashMap<>();

        for(CheckResult res : result)
        {
             if(res.getServiceTarget() == null || res.getServiceTarget().getName() == null) continue;
             String name = res.getServiceTarget().getName();
                 if(!grouped.containsKey(name)){
                     grouped.put(name,new ArrayList<>());
                 }
                 grouped.get(name).add(res);
        }
        for(Map.Entry<String,List<CheckResult>> entry : grouped.entrySet())
        {
         String serviceName = entry.getKey();
         List<CheckResult> checkForTheService = entry.getValue();
         if(checkForTheService == null || checkForTheService.isEmpty())
         {
             upTimeList.add(new UptimeDto(serviceName,0.0));
             continue;
         }
         int upcount = 0;
             for(CheckResult cr : checkForTheService )
             {
                  if(cr.getStatus() != null && cr.getStatus().equalsIgnoreCase("UP"))
                  {
                      upcount++;
                  }

             }
            double percentage = (upcount * 100.0) / checkForTheService.size();
            UptimeDto dto = new UptimeDto(serviceName,percentage);
            upTimeList.add(dto);
        }
        return upTimeList;

    }


    public String checkAll(){
          performHealthChecks();
        return "all-check successfully";

    }



    @GetMapping("/add-service")
     public String addService(@RequestParam String  name,@RequestParam String url){
     ServiceTarget service = new ServiceTarget(name, url);
      repository.save(service);
      return "successfully-Created";

    }

    RestTemplate restTemplate = new RestTemplate();
    @GetMapping("/check")
    public String getStatus() {

        String url = "https://thiswebsitedoesnotexist12345.com";


        try {
            restTemplate.getForEntity(url, String.class);
            return "UP";

        } catch (Exception e) {
            return "Down";
        }
    }
}
