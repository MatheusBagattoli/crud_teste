package com.teste.crud_produtos.Controller;

import com.teste.crud_produtos.Dto.ProdutoDto;
import com.teste.crud_produtos.Entity.ProdutoEntity;
import com.teste.crud_produtos.Service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

   //listar produtos
    @GetMapping
    public String listarProdutos(Model model){
        model.addAttribute("produtos", produtoService.listarProdutos());
        return "produtos";
    }

    //Abrir formulário de cadastro
    @GetMapping("/novo")
    public String abrirCadastro(Model model){
        model.addAttribute("produto", new ProdutoDto());

        return "formulario-produto";
    }

    //salvar produto
    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute ProdutoDto dto, RedirectAttributes redirectAttributes){
        ProdutoEntity produto = new ProdutoEntity();

        produto.setNomeProduto(dto.getNomeProduto());
        produto.setDescProduto(dto.getDescProduto());
        produto.setQuantidadeProduto(dto.getQuantidadeProduto());
        produto.setPrecoProduto(dto.getPrecoProduto());

        produtoService.salvarProduto(produto);

        redirectAttributes.addFlashAttribute("sucesso", "produto cadastrado com sucesso");

        return "redirect:/produtos";
    }

    //abrir formulário de edição
    @GetMapping("/editar/{id}")
    public String abrirEdicao(@PathVariable Long id, Model model){
        ProdutoEntity produto = produtoService.buscarProdutoPorId(id);

        ProdutoDto dto = new ProdutoDto();

        dto.setNomeProduto(produto.getNomeProduto());
        dto.setDescProduto(produto.getDescProduto());
        dto.setQuantidadeProduto(produto.getQuantidadeProduto());
        dto.setPrecoProduto(produto.getPrecoProduto());

        model.addAttribute("produto", dto);
        model.addAttribute("id", id);

        return "formulario-produto";
    }

    //atualizar produto
    @PostMapping("/atualizar/{id}")
    public String atualizarProduto(@PathVariable Long id, @ModelAttribute ProdutoDto dto, RedirectAttributes redirectAttributes){

        ProdutoEntity produto = new ProdutoEntity();

        produto.setNomeProduto(dto.getNomeProduto());
        produto.setDescProduto(dto.getDescProduto());
        produto.setQuantidadeProduto(dto.getQuantidadeProduto());
        produto.setPrecoProduto(dto.getPrecoProduto());

        produtoService.atualizarProdutos(id, produto);

        redirectAttributes.addFlashAttribute("sucesso", "produto atualizado com sucesso");

        return "redirect:/produtos";
    }

    //excluir produtos
    @PostMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id, RedirectAttributes redirectAttributes){
        produtoService.excluirProduto(id);

        redirectAttributes.addFlashAttribute("sucesso", "Produto excluido com sucesso");

        return "redirect:/produtos";
    }
}
