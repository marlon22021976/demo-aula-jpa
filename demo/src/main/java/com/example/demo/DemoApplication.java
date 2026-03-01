package com.example.demo;

import com.example.demo.models.Autor;
import com.example.demo.models.Categoria;
import com.example.demo.models.Editora;
import com.example.demo.models.Livro;
import com.example.demo.models.User;
import com.example.demo.repositories.AutorRepository;
import com.example.demo.repositories.CategoriaRepository;
import com.example.demo.repositories.EditoraRepository;
import com.example.demo.repositories.LivroRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(
            AutorRepository autorRepository,
            EditoraRepository editoraRepository,
            CategoriaRepository categoriaRepository,
            LivroRepository livroRepository,
            UserRepository userRepository) {
        
        return args -> {
            System.out.println("⏳ Iniciando a carga de dados para teste no banco de dados...");

            // 1. Criar e salvar Autor
            Autor autor = new Autor();
            autor.setNome("Machado de Assis");
            autor.setEmail("machado@literatura.com");
            autorRepository.save(autor);

            // 2. Criar e salvar Editora
            Editora editora = new Editora();
            editora.setNome("Editora Nova Era");
            editora.setEndereco("Rua das Letras, 123 - Centro");
            editoraRepository.save(editora);

            // 3. Criar e salvar Categoria
            Categoria categoria = new Categoria();
            categoria.setNome("Ficção Brasileira");
            categoria.setDescricao("Livros clássicos da literatura nacional");
            categoriaRepository.save(categoria);

            // 4. Criar e salvar Livro (vinculando os objetos salvos acima)
            Livro livro = new Livro();
            livro.setTitulo("Dom Casmurro");
            livro.setIsbn("978-85-00000-00-1");
            livro.setAutor(autor);
            livro.setEditora(editora);
            livro.setCategoria(categoria);
            livroRepository.save(livro);

            // 5. Criar e salvar User (da classe que você enviou antes)
            User user = new User();
            user.setUsername("marlon_admin");
            user.setPassword("senhaSegura123");
            userRepository.save(user);

            System.out.println("✅ Dados gravados com sucesso nas tabelas!");
            System.out.println("📚 Livro salvo: " + livro.getTitulo() + " | Autor: " + livro.getAutor().getNome());
            System.out.println("👤 Usuário salvo: " + user.getUsername());
        };
    }
}