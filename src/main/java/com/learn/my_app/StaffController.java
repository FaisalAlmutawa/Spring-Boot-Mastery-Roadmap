package com.learn.my_app;


import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaffController {

   @GetMapping("/staffdetails")
    public String grtStaffdetails(Model model)
    {
        Staff myStaff =new Staff(10000,"shahad","doctor");
        model.addAttribute("staff",myStaff);
        return "staffdetails";
    }
    @GetMapping("/")
    public String sayHello()
    {
       return "Hello";
    }
}


