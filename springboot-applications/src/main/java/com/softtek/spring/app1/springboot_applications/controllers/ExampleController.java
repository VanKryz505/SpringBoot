package com.softtek.spring.app1.springboot_applications.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.softtek.spring.app1.springboot_applications.models.Empleados;

@Controller
public class ExampleController {    

@GetMapping("/detalles_info")

    public String info(Model model){
        System.out.println("Entra al controller"); 
        Empleados empleado1 = new Empleados("Juan", "Dominguez", "Benito Juarez", "Gerente", 35, 558106, 001);
        model.addAttribute("trabajador", empleado1);
        return "detalles_info";
    }

}
