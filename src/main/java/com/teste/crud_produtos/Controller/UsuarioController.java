package com.teste.crud_produtos.Controller;

import com.teste.crud_produtos.Dto.UsuarioDto;
import com.teste.crud_produtos.Entity.UsuarioEntity;
import com.teste.crud_produtos.Service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    //Abrir a tela de login
    @GetMapping("/")
    public String abrirLogin(){
        return "login";
    }

    //validar login
    @PostMapping("/login")
    public String realizarLogin(@RequestParam String email,
                                @RequestParam String senha,
                                RedirectAttributes redirectAttributes){
        boolean valido = usuarioService.validarLogin(email, senha);

        if (!valido){
            redirectAttributes.addFlashAttribute("erro", "Email ou senha inválidos");
            return "redirect:/";
        }

        return "redirect:/home";
    }

    //abrir tela inicial
    @GetMapping("/home")
    public String abrirTelaInicial(){
        return "home";
    }

    //abrir tela de cadastro
    @GetMapping("/cadastro")
    public String abrirCadastro(Model model){
        model.addAttribute("usuario", new UsuarioDto());

        return "cadastro";
    }

    //cadastrar usuario
    @PostMapping("/cadastrar")
    public String cadastrarUsuario(@ModelAttribute UsuarioDto dto, RedirectAttributes redirectAttributes){
        try{
            UsuarioEntity usuario = new UsuarioEntity(null, dto.getEmail(), dto.getSenha(), dto.getNomeUsuario());

            usuarioService.cadastrarUsuario(usuario);

            redirectAttributes.addFlashAttribute("sucesso", "usuário cadastrado com sucesso");

            return "redirect:/home";

        }catch (IllegalArgumentException e){
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/cadastro";

    }

}
