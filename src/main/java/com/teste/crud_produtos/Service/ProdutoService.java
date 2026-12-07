package com.teste.crud_produtos.Service;

import com.teste.crud_produtos.Entity.ProdutoEntity;
import com.teste.crud_produtos.Repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    //cadastrar produto
    public ProdutoEntity salvarProduto(ProdutoEntity produto){

        if (produto.getNomeProduto() == null || produto.getNomeProduto().isEmpty()){
            throw new IllegalArgumentException("O nome do produto é obrigatório");
        }

        if (produto.getDescProduto() == null || produto.getDescProduto().isEmpty()){
            throw new IllegalArgumentException("A descrição do produto é obrigatória");
        }

        if (produto.getQuantidadeProduto() == null || produto.getQuantidadeProduto() <= 0){
            throw new IllegalArgumentException("A quantidade do produto deve ser maior que zero!");
        }

        if (produto.getPrecoProduto() == null || produto.getPrecoProduto() <= 0){
            throw new IllegalArgumentException("O preço do produto não deve ser menor que zero!");
        }

        return produtoRepository.save(produto);
    }

    //listar todos os produtos cadastrados
    public List<ProdutoEntity> listarProdutos(){
        return produtoRepository.findAll();
    }

    //buscar produto por id
    public ProdutoEntity buscarProdutoPorId(Long id){
        Optional<ProdutoEntity> produto = produtoRepository.findById(id);

        if (produto.isEmpty()){
            throw new IllegalArgumentException("O produto não foi encontrado");
        }

        return produto.get();
    }

    //metodo para atualizar produtos
    public ProdutoEntity atualizarProdutos(Long id, ProdutoEntity produtosAtualizados){
        ProdutoEntity produto = buscarProdutoPorId(id);

        if (produtosAtualizados.getNomeProduto() != null && !produtosAtualizados.getNomeProduto().isEmpty()){
            produto.setNomeProduto(produtosAtualizados.getNomeProduto());
        }

        if (produtosAtualizados.getDescProduto() != null && !produtosAtualizados.getDescProduto().isEmpty()){
            produto.setDescProduto(produtosAtualizados.getDescProduto());
        }

        if (produtosAtualizados.getQuantidadeProduto() != null && produtosAtualizados.getQuantidadeProduto() > 0){
            produto.setQuantidadeProduto(produtosAtualizados.getQuantidadeProduto());
        }

        if (produtosAtualizados.getPrecoProduto() != null && produtosAtualizados.getPrecoProduto() > 0){
            produto.setPrecoProduto(produtosAtualizados.getPrecoProduto());
        }

        return produtoRepository.save(produto);
    }

    //metodo para excluir produto
    public void excluirProduto(Long id){
        ProdutoEntity produto = buscarProdutoPorId(id);

        produtoRepository.delete(produto);
    }
}