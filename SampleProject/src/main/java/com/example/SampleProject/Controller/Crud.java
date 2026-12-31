package com.example.SampleProject.Controller;

import com.example.SampleProject.Model.Stud;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
public class Crud {

    ArrayList<Stud> arr = new ArrayList<Stud>();

    @GetMapping("/")
    public String view(Model model)
    {
        model.addAttribute("studs",arr);
        return "view";
    }

    @GetMapping("/add")
    public String add(Model model)
    {
        model.addAttribute("stud", new Stud());
        return "add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Stud stud)
    {
        arr.add(stud);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id,Model model)
    {
        for(Stud s: arr) {
            if (s.getStuid() == id) {
                model.addAttribute("editstud", s);
                return "update";
            }
        }
        return "redirect:/";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable int id,@ModelAttribute Stud updatestud){
        System.out.println(updatestud.getStuname()+" "+updatestud.getStumark());
        int i;
        for(i=0;i<arr.size();i++) {
            if (arr.get(i).getStuid() == id) {
                arr.set(i,updatestud);
                return "redirect:/";
            }
        }
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id)
    {
        int i;
        for(i=0;i<arr.size();i++) {
            if (arr.get(i).getStuid() == id) {
                arr.remove(i);
                return "redirect:/";
            }
        }
        return "redirect:/";
    }

}
