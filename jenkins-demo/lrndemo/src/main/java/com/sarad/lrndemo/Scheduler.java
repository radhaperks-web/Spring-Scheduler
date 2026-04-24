import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
 
@Component
public class Scheduler {

    @Scheduled(cron = "0 0/10 * * * ?")
    public void executeEveryTenMinutes() {
        System.out.println("Running scheduled task every 10 minutes");
    }

    public static void main(String[] args) {
        Scheduler scheduler = new Scheduler();
        //scheduler.executeEveryTenMinutes();
        System.out.println("Scheduler is running...");
    }
}
