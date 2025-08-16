package com.challenge.alura.literalura.service;

import com.challenge.alura.literalura.model.Book;
import com.challenge.alura.literalura.model.Author;
import com.challenge.alura.literalura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class GutendexService {

    @Autowired
    private BookRepository bookRepository;

    private final String API_URL = "https://gutendex.com/books/";

    public void fetchAndSaveBook(int id) {
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(API_URL + id, String.class);

        JSONObject bookJson = new JSONObject(response);
        String title = bookJson.optString("title");

        JSONArray authorsArray = bookJson.optJSONArray("authors");
        List<Author> authors = new ArrayList<>();
        if (authorsArray != null && !authorsArray.isEmpty()) {
            for (int i = 0; i < authorsArray.length(); i++) {
                JSONObject authorObj = authorsArray.getJSONObject(i);
                Author author = new Author();
                author.setName(authorObj.optString("name"));
                author.setBirthYear(authorObj.isNull("birth_year") ? null : authorObj.optInt("birth_year"));
                author.setDeathYear(authorObj.isNull("death_year") ? null : authorObj.optInt("death_year"));
                authors.add(author);
            }
        }

        JSONArray languagesArray = bookJson.optJSONArray("languages");
        String language = languagesArray != null && !languagesArray.isEmpty() ? languagesArray.getString(0) : "";

        JSONObject formats = bookJson.optJSONObject("formats");
        String downloadUrl = formats != null ? formats.optString("text/html") : "";

        Book book = new Book();
        book.setTitle(title);
        book.setAuthors(authors);
        book.setLanguage(language);
        book.setDownloadUrl(downloadUrl);

        bookRepository.save(book);
    }
}