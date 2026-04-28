package br.edu.ifpr.lista_um;

import java.net.http.HttpRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.websocket.server.PathParam;


@Controller
@RequestMapping("/exercicio2")
@ResponseBody
public class Requisicoes {
    @GetMapping("/requisicao")
    public String requisicao(HttpServletRequest request) {

        String metodo = request.getMethod();
        String URI = request.getRequestURI();
        String URL = request.getRequestURL().toString();
        String protocolo = request.getProtocol();

        String resultado = metodo + " -- " + URI + " -- " + URL + " " + protocolo;
        return resultado;
       
    }

    @GetMapping("/bebidas/{type}")
    @ResponseBody
    public String bebidas(@PathVariable(value = "type") String type) {
        return "A categoria de bebidas escolhida foi: " + type;
    }
    
    
}
