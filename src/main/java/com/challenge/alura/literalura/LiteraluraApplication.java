package com.challenge.alura.literalura;

import com.challenge.alura.literalura.model.Book;
import com.challenge.alura.literalura.model.Author;
import com.challenge.alura.literalura.repository.BookRepository;
import com.challenge.alura.literalura.repository.AuthorRepository;
import com.challenge.alura.literalura.service.GutendexClient;
import com.challenge.alura.literalura.view.LiteraturaConsolaUI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepo;
    @Autowired
    private AuthorRepository authorRepo;
    @Autowired
    private GutendexClient gutendexClient;

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        LiteraturaConsolaUI ui = new LiteraturaConsolaUI();

        boolean salir = false;
        while (!salir) {
            ui.mostrarMenuPrincipal();
            String input = scanner.nextLine();
            int opcion;
            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                ui.mostrarError("Debes ingresar un número válido.");
                continue;
            }

            switch(opcion) {
                case 1:
                    String titulo = ui.pedirTituloLibro();
                    Book libroApi = null;
                    try {
                        libroApi = gutendexClient.fetchBookByTitle(titulo);
                    } catch (Exception e) {
                        ui.mostrarError("Error consultando la API: " + e.getMessage());
                        break;
                    }
                    if (libroApi == null) {
                        ui.mostrarError("No se encontró el libro con ese título.");
                        break;
                    }
                    List<Book> librosExistentes = bookRepo.findByTitleAndLanguage(libroApi.getTitle(), libroApi.getLanguage());
                    if (!librosExistentes.isEmpty()) {
                        ui.mostrarError("El libro ya existe en el catálogo (" + librosExistentes.size() + " coincidencias). No se guardará nuevamente.");
                        break;
                    }
                    bookRepo.save(libroApi);
                    ui.mostrarLibroGuardado(libroApi);
                    break;
                case 2:
                    List<Book> listaLibros = bookRepo.findAll();
                    ui.mostrarLibros(listaLibros);
                    break;

                case 3:
                    List<Author> listaAutores = authorRepo.findAll();
                    ui.mostrarAutores(listaAutores);
                    break;

                case 4:
                    int anioConsulta = ui.pedirAnio();
                    List<Author> autoresVivos = authorRepo.findByBirthYearLessThanEqualAndDeathYearGreaterThanEqualOrDeathYearIsNull(anioConsulta, anioConsulta);
                    ui.mostrarAutoresVivos(autoresVivos, anioConsulta);
                    break;

                case 5:
                    String idiomaConsulta = ui.pedirIdioma();
                    int cantidad = bookRepo.findAll().stream()
                            .filter(b -> b.getLanguage().equalsIgnoreCase(idiomaConsulta))
                            .toArray().length;
                    ui.mostrarCantidadLibrosPorIdioma(idiomaConsulta, cantidad);
                    break;

                case 0:
                    ui.mostrarMensaje("¡Hasta luego!");
                    salir = true;
                    break;

                default:
                    ui.mostrarError("Opción inválida.");
                    break;
            }
        }
    }
}