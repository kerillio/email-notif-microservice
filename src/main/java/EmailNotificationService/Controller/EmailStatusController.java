package EmailNotificationService.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emails")
public class EmailStatusController {

    private boolean isBroken = false;


    //Status check endpoint
    @GetMapping("/status")
    public String getStatus() {
        if (isBroken) {
            //imitate runtime
            throw new RuntimeException("Email service is broken");
        }
        return "Email service is UP";
    }


    //Check initialize endpoint
    @PostMapping("/toggle-break")
    public String toggleBroken(@RequestParam boolean broken) {
        this.isBroken = broken;
        return "Broken status set to: " + broken;
    }
}
