package com.challenge.alura.literalura.controller;

import com.challenge.alura.literalura.service.GutendexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private GutendexService gutendexService;

    @PostMapping("/fetch/{id}")
    public String fetchBook(@PathVariable int id) throws Exception {
        gutendexService.fetchAndSaveBook(id);
        return "Book fetched and saved!";
    }
}
