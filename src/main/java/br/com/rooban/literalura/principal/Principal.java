package br.com.rooban.literalura.principal;

import br.com.rooban.literalura.service.GutendexService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal {

    private final GutendexService gutendexService;

    public Principal(GutendexService gutendexService) {
        this.gutendexService = gutendexService;
    }

    public void exibeMenu() {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o nome do livro: ");
        String nomeLivro = leitura.nextLine();

        gutendexService.buscarELancarLivros(nomeLivro);
    }
}
