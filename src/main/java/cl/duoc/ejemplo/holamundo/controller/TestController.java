package cl.duoc.ejemplo.holamundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/hola")
    public String holamundo(){
        return "HOLA MUNDO";
    }
}
