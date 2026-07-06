package com.loginyregistro.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.loginyregistro.modelos.Usuario;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {

    @Autowired
    private UsuarioServicio serv;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("nuevoUsuario", new Usuario());
        model.addAttribute("nuevoLogin", new LoginUsuario());
        return "index";
    }

    @PostMapping("/procesa/registro")
    public String registro(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario, 
                           BindingResult result, Model model, HttpSession session) {
        Usuario usuarioReg = serv.registrar(nuevoUsuario, result);
        if(result.hasErrors()) {
            model.addAttribute("nuevoLogin", new LoginUsuario());
            return "index";
        }
        session.setAttribute("usuarioLogueado", usuarioReg);
        return "redirect:/inicio";
    }

    @PostMapping("/procesa/login")
    public String login(@Valid @ModelAttribute("nuevoLogin") LoginUsuario nuevoLogin, 
                        BindingResult result, Model model, HttpSession session) {
        Usuario usuarioLog = serv.login(nuevoLogin, result);
        if(result.hasErrors()) {
            model.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }
        session.setAttribute("usuarioLogueado", usuarioLog);
        return "redirect:/inicio";
    }

    @GetMapping("/inicio")
    public String inicio(HttpSession session) {
        if(session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/";
        }
        return "inicio";
    }
}