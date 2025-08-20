package br.com.rooban.literalura.service;

import br.com.rooban.literalura.dto.AutoresDTO;
import br.com.rooban.literalura.dto.LivroDTO;
import br.com.rooban.literalura.dto.ResultadoLivrosDTO;
import br.com.rooban.literalura.model.Autor;
import br.com.rooban.literalura.model.Livro;
import br.com.rooban.literalura.repository.AutorRepository;
import br.com.rooban.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

@Service
public class GutendexService {

    private static final String API_URL = "https://gutendex.com/books/?search=";

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private ConverteDados conversor;


    public ResultadoLivrosDTO buscarLivros(String termo) {
        String url = API_URL + termo.replace(" ", "+") + "&languages=pt";
        String json = consumirApi(url);
        return conversor.obterDados(json, ResultadoLivrosDTO.class);
    }

    public void buscarELancarLivros(String termo) {
        ResultadoLivrosDTO resultado = buscarLivros(termo);

        if (resultado.results() == null || resultado.results().isEmpty()) {
            System.out.println("⚠️ Nenhum livro encontrado.");
        } else {
            resultado.results().forEach(this::salvarLivro);
        }
    }

    private void salvarLivro(LivroDTO livroDto) {
        AutoresDTO autorDto = (livroDto.autor() == null || livroDto.autor().isEmpty()) ? null : livroDto.autor().get(0);

        Autor autor = null;
        if (autorDto != null) {
            String nomeNormalizado = autorDto.nome().trim();

            autor = autorRepository.findByNomeIgnoreCase(nomeNormalizado)
                    .orElseGet(() -> autorRepository.save(new Autor(
                            nomeNormalizado,
                            autorDto.anoDeNascimento(),
                            autorDto.anoDeFalecimento()
                    )));

        }

        String idioma = (livroDto.idiomas() == null || livroDto.idiomas().isEmpty()) ? "Desconhecido" : livroDto.idiomas().get(0);

        Livro livro = new Livro(
                livroDto.titulo(),
                idioma,
                livroDto.numeroDeDownload(),
                autor
        );

        livroRepository.save(livro);
        System.out.println("✅ Livro salvo: " + livro.getTitulo());
    }

    private String consumirApi(String url) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao consumir API: " + e.getMessage());
        }
    }
}
