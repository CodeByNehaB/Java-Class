package Mypack1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class ModelController {

    @RequestMapping("/index")
    public String home(Model model){
        model.addAttribute("name", "John");
        model.addAttribute("id", 11);

        return "spring";
    }
}
