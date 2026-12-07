package com.teste.crud_produtos.Service;

import com.teste.crud_produtos.Entity.UsuarioEntity;
import com.teste.crud_produtos.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    //metodo para cadastrar o Usuario
    public UsuarioEntity cadastrarUsuario(UsuarioEntity usuario) {
        if (usuario.getNomeUsuario() == null || usuario.getNomeUsuario().isEmpty()){
            throw new IllegalArgumentException("O nome é obrigatório");
        }

        //ve se o email esta vazio
        if (usuario.getEmail() == null || usuario.getEmail().isEmpty()){
            throw new IllegalArgumentException("O email é obrigatório");
        }

        //ve se a senha esta vazia
        if(usuario.getSenha() == null || usuario.getSenha().isEmpty()){
            throw new IllegalArgumentException("A senha é obrigatória");
        }

        //ve se o email já existe
        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new IllegalArgumentException("O email já esta cadastrado");
        }

        //salva o usuario se não entrar em nenhum if
        return usuarioRepository.save(usuario);
    }

    //Metodo para Listar todos os Usuários cadastrados
    public List<UsuarioEntity> listarUsuarios(){
        return usuarioRepository.findAll();
    }

    //Metodo para buscar um usuario pelo id dele
    public UsuarioEntity buscarUsuarioPorId(Long id){
        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);

        //se o usuario esta vazio
        if (usuario.isEmpty()){
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        //se não entrar no if o usuario foi encontrado
        return usuario.get();
    }

    //Metodo para atualizar um usuario
    public UsuarioEntity atualizarUsuario(Long id, UsuarioEntity novosDados){
        UsuarioEntity usuario = buscarUsuarioPorId(id);


        if (novosDados.getNomeUsuario() != null && !novosDados.getNomeUsuario().isEmpty()){
            usuario.setNomeUsuario(novosDados.getNomeUsuario());
        }

        if (novosDados.getEmail() != null && !novosDados.getEmail().isEmpty()){
            usuario.setEmail(novosDados.getEmail());
        }

        return usuarioRepository.save(usuario);
    }

    //Metodo para excluir um usuario
    public void excluirUsuario(Long id){
        UsuarioEntity usuario = buscarUsuarioPorId(id);

        usuarioRepository.delete(usuario);
    }

    //Validação de Login
    public boolean validarLogin(String email, String senha){

        if (email == null && senha == null){
            return false;
        }

        Optional<UsuarioEntity> usuario = usuarioRepository.findByEmail(email);

        if (usuario.isEmpty()){
            return false;
        }

        if (!senha.equals(usuario.get().getSenha())){
            return false;
        }

        return true;
    }


}
