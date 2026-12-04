package contact_form;

import org.springframework.web.bind.annotation.*;

@RestController
public class ContactController {

    @PostMapping("/contact")
    public String handleContact(@RequestParam String name,
                                @RequestParam String email,
                                @RequestParam String message) {
        
        System.out.println("========== NEW FORM SUBMISSION ==========");
        System.out.println("Name    : " + name);
        System.out.println("Email   : " + email);
        System.out.println("Message : " + message);
        System.out.println("=========================================");
        
        return "<h2 style='text-align:center; font-family:sans-serif; margin-top:50px;'>Thank you " + name + "! Your message has been received.</h2>";
    }
}