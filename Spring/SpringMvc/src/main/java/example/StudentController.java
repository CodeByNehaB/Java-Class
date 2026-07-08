package example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;



@Controller
public class StudentController {

    List<Student> studentList = new ArrayList<>();

    @GetMapping("/")
    public String spring() {
        return "spring";
    }

    @GetMapping("/studentForm")
    public String studentForm(Model model) {

           model.addAttribute("student", new Student());

        return "student-form";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute Student student,
                              Model model) {

        studentList.add(student);

        model.addAttribute("students", studentList);

        return "student-list";
    }

    @GetMapping("/students")
    public String showStudents(Model model) {

        model.addAttribute("students", studentList);

        return "student-list";
    }

}