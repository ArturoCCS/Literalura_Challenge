package com.challenge.alura.literalura.service;

import com.challenge.alura.literalura.model.Book;
import com.challenge.alura.literalura.model.Author;
import com.challenge.alura.literalura.repository.AuthorRepository;
import com.challenge.alura.literalura.repository.BookRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Service
public class GutendexClient {
    private static final String BASE_URL = "https://gutendex.com/books/?search=";
    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private AuthorRepository authorRepo;
    @Autowired
    private BookRepository bookRepo;

    public Book fetchBookByTitle(String title) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + title.replace(" ", "%20")))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JsonNode root = mapper.readTree(response.body());

        if (root.has("results") && !root.get("results").isEmpty()) {
            JsonNode firstBook = root.get("results").get(0);

            Book book = new Book();
            book.setTitle(firstBook.get("title").asText());
            book.setLanguage(firstBook.get("languages").get(0).asText());
            book.setDownloadCount(firstBook.get("download_count").asInt());

            JsonNode authorsArray = firstBook.get("authors");
            List<Author> managedAuthors = new ArrayList<>();
            if (authorsArray != null && !authorsArray.isEmpty()) {
                for (JsonNode authorNode : authorsArray) {
                    String name = authorNode.get("name").asText();
                    Integer birthYear = authorNode.get("birth_year").isNull() ? null : authorNode.get("birth_year").asInt();
                    Integer deathYear = authorNode.get("death_year").isNull() ? null : authorNode.get("death_year").asInt();

                    System.out.printf("Buscando autor: %s, nacimiento: %s, muerte: %s%n", name, birthYear, deathYear);

                    List<Author> existingAuthors = authorRepo.findByNameAndBirthYearAndDeathYear(name, birthYear, deathYear);
                    if (existingAuthors != null && !existingAuthors.isEmpty()) {
                        System.out.printf("Autor EXISTENTE encontrado: %s (ID: %s)%n", existingAuthors.getFirst().getName(), existingAuthors.getFirst().getId());
                        managedAuthors.add(existingAuthors.getFirst());
                    } else {
                        Author newAuthor = new Author();
                        newAuthor.setName(name);
                        newAuthor.setBirthYear(birthYear);
                        newAuthor.setDeathYear(deathYear);
                        Author savedAuthor = authorRepo.save(newAuthor);
                        System.out.printf("Autor NUEVO guardado: %s (ID: %s)%n", savedAuthor.getName(), savedAuthor.getId());
                        managedAuthors.add(savedAuthor);
                    }
                }
            }
            book.setAuthors(managedAuthors);

            JsonNode formatsNode = firstBook.get("formats");
            String downloadUrl = "";
            if (formatsNode != null && formatsNode.has("text/html")) {
                downloadUrl = formatsNode.get("text/html").asText();
            }
            book.setDownloadUrl(downloadUrl);

            System.out.printf("Asociando autores al libro: %s%n", book.getTitle());
            for (Author a : book.getAuthors()) {
                System.out.printf("  Autor asociado: %s (ID: %s)%n", a.getName(), a.getId());
            }

            System.out.println("Guardando libro en la base de datos...");
            bookRepo.save(book);
            System.out.println("Libro guardado con éxito.");

            return book;
        }
        return null;
    }
}