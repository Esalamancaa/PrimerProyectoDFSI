package cl.servicio.microservicio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SegundoMensaje {

    @GetMapping("/descripcion")
    public String segundoMensaje(){

        return "Esta pagina no tiene descripcion";
    }

}
