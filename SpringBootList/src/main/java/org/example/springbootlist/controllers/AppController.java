package org.example.springbootlist.controllers;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AppController {
    private final OllamaChatModel chatModel;

    private List<String> items = new ArrayList<>(List.of("Producto A", "Producto B"));

    public AppController(OllamaChatModel chatModel) {
        this.chatModel = chatModel;
    }
    @GetMapping("/listado")
    public String verListado(Model model) {
        model.addAttribute("lista", items);
        return "listado"; // Nombre del archivo HTML
    }

    @GetMapping("/crear")
    public String mostrarFormulario() {
        return "formulario"; // Nombre del archivo HTML
    }

    @PostMapping("/crear")
    public String guardarItem(@RequestParam String nombre, Model model) {

        String prompt = "Genera una descripción muy breve (10 palabras) para un producto llamado: " + nombre;
        String descripcionIA = chatModel.call(prompt);

        items.add(nombre + " - " + descripcionIA);

        return "redirect:/listado";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}