package com.springlove.demo.controller;

import com.springlove.demo.entity.Book;
import com.springlove.demo.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class HomeController {
    private final BookService bookService;

    public HomeController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String getAllBook(
            Model model
    ){
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "dashboard";
    }

    @GetMapping("/addnewbook")
    public String addNewBook(Model model) {
        model.addAttribute("book", new Book());
        return "addnew";
    }

    @PostMapping("/addnewbook")
    public String addNewBook(
            Model model,
            @Validated @ModelAttribute Book book,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "addnew";
        }

        bookService.addNewBook(book);
        return "redirect:/dashboard";
    }

    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam int id, Model model) {
        Book book = bookService.findBookById(id);

        if (book == null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("book", book);

        return "addnew";
    }

    @GetMapping("/delete")
    public String deleteBookById(@RequestParam int id) {
        bookService.deleteBookById(id);
        return  "redirect:/dashboard";
    }

}
