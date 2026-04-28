package br.edu.ifpr.lista_um;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloWorld {

    @GetMapping("/")
    public String hello() {
        return "Olá mundo";
    }

    @GetMapping("/requisicao")
    public String requisicao(HttpServletRequest request) {
        String metodo = request.getMethod();
        String url = request.getRequestURL().toString();
        String protocolo = request.getProtocol();

        return String.format("Método: %s <br> URL: %s <br> Protocolo: %s", metodo, url, protocolo);
    }

    @GetMapping("/cabecalho")
    public String cabecalho(HttpServletRequest request) {
        String host = request.getHeader("Host");
        String userAgent = request.getHeader("User-Agent");
        String acceptEncoding = request.getHeader("Accept-Encoding");
        String acceptLanguage = request.getHeader("Accept-Language");

        return String.format("Host: %s <br> User-Agent: %s <br> Accept-Encoding: %s <br> Accept-Language: %s", 
                host, userAgent, acceptEncoding, acceptLanguage);
    }

    @GetMapping("/saudacao")
    public String saudacao(@RequestParam(name = "nome") String nome) {
        return String.format("Olá, %s!", nome);
    }
}
