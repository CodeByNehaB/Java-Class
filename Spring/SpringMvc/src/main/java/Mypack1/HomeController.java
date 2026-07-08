package Mypack1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller  // controlleing the method with xml file
public class HomeController {


    @RequestMapping("/hello")  // address of the url
    public ModelAndView getPage(){
        ModelAndView m = new ModelAndView();  // create the object of the class
        m.setViewName("welcome");   // called the jsp class
        return m;
    }

}
