package com.challenge.alura.literalura.view;

import com.challenge.alura.literalura.model.Book;
import com.challenge.alura.literalura.model.Author;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class LiteraturaConsolaUI {

    public static final String ANSI_RESET   = "\u001B[0m";
    public static final String ANSI_GREEN   = "\u001B[32m";
    public static final String ANSI_BLUE    = "\u001B[34m";
    public static final String ANSI_YELLOW  = "\u001B[33m";
    public static final String ANSI_CYAN    = "\u001B[36m";
    public static final String ANSI_PURPLE  = "\u001B[35m";
    public static final String ANSI_RED     = "\u001B[31m";
    public static final String SEPARATOR    = ANSI_PURPLE + "======================================" + ANSI_RESET;

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenuPrincipal() {
        System.out.println(SEPARATOR);
        System.out.println(ANSI_GREEN + "        CATÁLOGO DE LIBROS" + ANSI_RESET);
        System.out.println(SEPARATOR);
        System.out.println(ANSI_CYAN + "1. Buscar libro por título" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "2. Listar libros registrados" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "3. Listar autores registrados" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "4. Listar autores vivos en un determinado año" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "5. Cantidad de libros por idioma" + ANSI_RESET);
        System.out.println(ANSI_RED + "0. Salir" + ANSI_RESET);
        System.out.print(ANSI_YELLOW + "Selecciona opción: " + ANSI_RESET);
    }

    public String pedirTituloLibro() {
        System.out.print(ANSI_BLUE + "Título del libro: " + ANSI_RESET);
        return scanner.nextLine();
    }

    public String pedirIdioma() {
        System.out.print(ANSI_BLUE + "Idioma a consultar (por ejemplo: 'en', 'es'): " + ANSI_RESET);
        return scanner.nextLine();
    }

    public int pedirAnio() {
        System.out.print(ANSI_BLUE + "Año para consulta de autores vivos: " + ANSI_RESET);
        return Integer.parseInt(scanner.nextLine());
    }

    public void mostrarLibros(List<Book> libros) {
        System.out.println(SEPARATOR);
        System.out.println(ANSI_GREEN + "LISTA DE LIBROS" + ANSI_RESET);
        System.out.println(SEPARATOR);

        if (libros == null || libros.isEmpty()) {
            System.out.println(ANSI_RED + "No hay libros registrados." + ANSI_RESET);
            return;
        }

        for (int i = 0; i < libros.size(); i++) {
            Book libro = libros.get(i);
            System.out.printf(ANSI_YELLOW + "%2d) " + ANSI_RESET + ANSI_BLUE + "Título: %-30s" + ANSI_RESET + " | Idioma: %-5s | Descargas: %-7d\n",
                    i + 1, libro.getTitle(), libro.getLanguage(), libro.getDownloadCount());
            System.out.println("    " + ANSI_PURPLE + "Autor(es): " + ANSI_RESET +
                    (libro.getAuthors() != null && !libro.getAuthors().isEmpty()
                            ? libro.getAuthors().stream()
                            .map(a -> a.getName() + " (" + a.getBirthYear() + "-" +
                                    (a.getDeathYear() != null ? a.getDeathYear() : "Vivo") + ")")
                            .collect(Collectors.joining(", "))
                            : "Desconocido"));
            System.out.println("    " + ANSI_CYAN + "URL: " + libro.getDownloadUrl() + ANSI_RESET);
            System.out.println(SEPARATOR);
        }
    }

    public void mostrarAutores(List<Author> autores) {
        System.out.println(SEPARATOR);
        System.out.println(ANSI_GREEN + "LISTA DE AUTORES" + ANSI_RESET);
        System.out.println(SEPARATOR);

        if (autores == null || autores.isEmpty()) {
            System.out.println(ANSI_RED + "No hay autores registrados." + ANSI_RESET);
            return;
        }

        for (int i = 0; i < autores.size(); i++) {
            Author autor = autores.get(i);
            System.out.printf(ANSI_YELLOW + "%2d) " + ANSI_RESET + ANSI_BLUE + "%-25s" + ANSI_RESET + " | Nacimiento: %-4d | Fallecimiento: %-7s\n",
                    i + 1, autor.getName(),
                    autor.getBirthYear(),
                    autor.getDeathYear() != null ? autor.getDeathYear().toString() : "Vivo");
            System.out.println(SEPARATOR);
        }
    }

    public void mostrarAutoresVivos(List<Author> autores, int anio) {
        System.out.println(SEPARATOR);
        System.out.println(ANSI_GREEN + "AUTORES VIVOS EN EL AÑO " + anio + ANSI_RESET);
        System.out.println(SEPARATOR);

        if (autores == null || autores.isEmpty()) {
            System.out.println(ANSI_RED + "No hay autores vivos en ese año." + ANSI_RESET);
            return;
        }

        for (Author autor : autores) {
            System.out.printf(ANSI_BLUE + "%-25s" + ANSI_RESET + " | Nacimiento: %-4d | Fallecimiento: %-7s\n",
                    autor.getName(),
                    autor.getBirthYear(),
                    autor.getDeathYear() != null ? autor.getDeathYear().toString() : "Vivo");
        }
        System.out.println(SEPARATOR);
    }

    public void mostrarCantidadLibrosPorIdioma(String idioma, int cantidad) {
        System.out.println(SEPARATOR);
        System.out.printf(ANSI_GREEN + "Cantidad de libros en idioma '%s': " + ANSI_RESET + ANSI_YELLOW + "%d\n" + ANSI_RESET, idioma, cantidad);
        System.out.println(SEPARATOR);
    }

    public void mostrarLibroGuardado(Book libro) {
        System.out.println(SEPARATOR);
        System.out.println(ANSI_GREEN + "¡Libro guardado exitosamente!" + ANSI_RESET);
        System.out.println(SEPARATOR);
        System.out.printf(ANSI_BLUE + "Título      : %s\n" + ANSI_RESET, libro.getTitle());
        System.out.printf(ANSI_BLUE + "Idioma      : %s\n" + ANSI_RESET, libro.getLanguage());
        System.out.printf(ANSI_BLUE + "Descargas   : %d\n" + ANSI_RESET, libro.getDownloadCount());
        System.out.printf(ANSI_BLUE + "URL         : %s\n" + ANSI_RESET, libro.getDownloadUrl());
        System.out.print(ANSI_PURPLE + "Autor(es)   : " + ANSI_RESET);
        if (libro.getAuthors() != null && !libro.getAuthors().isEmpty()) {
            System.out.println(libro.getAuthors().stream()
                    .map(a -> a.getName() + " (" + a.getBirthYear() + "-" +
                            (a.getDeathYear() != null ? a.getDeathYear() : "Vivo") + ")")
                    .collect(Collectors.joining(", ")));
        } else {
            System.out.println("Desconocido");
        }
        System.out.println(SEPARATOR);
    }

    public void mostrarError(String mensaje) {
        System.out.println(ANSI_RED + "¡ERROR! " + mensaje + ANSI_RESET);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(ANSI_GREEN + mensaje + ANSI_RESET);
    }
}