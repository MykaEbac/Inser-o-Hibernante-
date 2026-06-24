package com.example.primeiroAppSpring.controller;

import com.example.primeiroAppSpring.model.UsuarioForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class UsuarioController {
    @GetMapping("/cadastro")
    public String exibircadastro(Model model){
        //Criando formulario vazio
        model.addAttribute("usuarioForm", new UsuarioForm());

        model.addAttribute("titulopagina","cadastro");
        model.addAttribute("subtitulodapagina","Sistema de Gerenciamento de Estoque de Cozinha");
        return "cadastro";

    }
    @PostMapping("/cadastro")
    public String processarcadastro(@ModelAttribute UsuarioForm form,Model model) {
        if (!form.getSenha().equals(form.getConfirmarSenha())) {
            model.addAttribute("erro", "Erro,as senhas nao conferem");
            return "cadastro";
        }
        IO.println("Usuario criado com sucesso!");
        IO.println(form.getNome() + " " + form.getEmail());
        return "redirect:cadastro";
    }
    @GetMapping("/login")
    public String exibirlogin(Model model) {
        model.addAttribute("usuarioForm", new UsuarioForm());
        model.addAttribute("tituloPagina", "Login");
        model.addAttribute("subTituloPagina", "Sistema Gerenciamento de estoque de cozinha");
        return "login";
    }

    @PostMapping("/login")
    public String processarLogin(@ModelAttribute UsuarioForm form,Model model) {
        if (form.getEmail().endsWith("@df.senac.br")) {
            return "redirect:/";
        }
        model.addAttribute("erro","E-mail ou senha invalida");
        return "login";
    }
    @GetMapping("/alterarSenha")
    public String exibiralterarSenha(Model model) {
        model.addAttribute("usuarioForm", new UsuarioForm());
        model.addAttribute("tituloPagina", "alterarSenha");
        model.addAttribute("subTituloPagina", "Informe a sua senha");
        return "alterarSenha";
    }

   @PostMapping("/alterarSenha")
    public String processaralterarSenha(@ModelAttribute UsuarioForm form,Model model) {
       if (!form.getSenha().equals(form.getConfirmarSenha())) {
           model.addAttribute("erro","Erro as senhas nao conferem");
           return "alterarSenha";
       }
       model.addAttribute("sucesso", "Senha alterada com sucesso!");
       return "redirect:alterarSenha:";


   }

}
