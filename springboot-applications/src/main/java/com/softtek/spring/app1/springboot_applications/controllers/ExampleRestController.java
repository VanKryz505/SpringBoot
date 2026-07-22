package com.softtek.spring.app1.springboot_applications.controllers;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softtek.spring.app1.springboot_applications.models.Empleados;

@RestController
@RequestMapping("/api")
public class ExampleRestController {    
//@RequestMapping(path = "/detalles_info2", method = RequestMethod.GET)
@GetMapping("/detalles_info2")

    public Map <String, Object> detalles_info2(){                
        System.out.println("Entra al Rest controller");
        Empleados empleado1 = new Empleados("Juan", "Dominguez", "Benito Juarez", "Gerente", 35, 558106, 44);

        Map<String, Object> respuesta = new HashMap<>();      
        respuesta.put("EmpleadoDat", "Datos del Empleado");
        respuesta.put("Empleado", empleado1);

        return respuesta;
    }

}
