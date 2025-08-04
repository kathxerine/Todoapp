package com.example.todoapp.controllers;

import com.example.todoapp.model.TodoItem;
import com.example.todoapp.repositories.TodoItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.naming.directory.SearchResult;
import java.util.ArrayList;
import java.util.List;
@Controller
public class TodoController implements CommandLineRunner {

    private final TodoItemRepository todoItemRepository;

    public TodoController(TodoItemRepository todoItemRepository) {
        this.todoItemRepository = todoItemRepository;
    }

    @GetMapping("/home")
     public String index(Model model) {

        List<TodoItem> allTodos = todoItemRepository.findAll();
        model.addAttribute("allTodos", allTodos);
        model.addAttribute("newTodo", new TodoItem());

        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute TodoItem todoItem) {
        todoItemRepository.save(todoItem);

        return "redirect:/home";
    }

    @PostMapping("/delete/{id}")
    public String deleteTodoItem(@PathVariable("id") Long id) {
        todoItemRepository.deleteById(id);

        return "redirect:/home";
    }

    @PostMapping("/removeAll")
    public String removeAllItems() {
        todoItemRepository.deleteAll();

        return "redirect:/home";
    }

    @PostMapping("/searchByTitle")
    public String titleSearch(@RequestParam("titleSearch") String titleSearch, Model model) {
        model.addAttribute("titleSearch", titleSearch);
        List<TodoItem> allItems = todoItemRepository.findAll();
        List<TodoItem> searchResults = new ArrayList<>();

        for (TodoItem item : allItems) {
            String title = item.getTitle();
            if (title.contains(titleSearch)) {
                searchResults.add(item);
            }
        }

        model.addAttribute("allTodos", searchResults);
        model.addAttribute("newTodo", new TodoItem());

        return "index";

        }
    @PostMapping("/searchByPlace")
    public String placeSearch(@RequestParam("placeSearch") String placeSearch, Model model) {
        List<TodoItem> allItems = todoItemRepository.findAll();
        List<TodoItem> searchResults = new ArrayList<>();

        for (TodoItem item : allItems) {
            String place = item.getPlace();
            if (place.contains(placeSearch)) {
                searchResults.add(item);
            }
        }
        model.addAttribute("allTodos", searchResults);
        model.addAttribute("newTodo", new TodoItem());

    return "index";
}
    @PostMapping("/searchByTitleOrPlace")
    public String titleOrPlaceSearch(@RequestParam("titleOrPlaceSearch") String titleOrPlaceSearch, Model model) {
        List<TodoItem> allItems = todoItemRepository.findAll();
        List<TodoItem> searchResults = new ArrayList<>();

        for (TodoItem item : allItems) {
            String title = item.getTitle();
            String place = item.getPlace();
            if (title.contains(titleOrPlaceSearch)) {
                searchResults.add(item);
            } else if (place.contains(titleOrPlaceSearch)) {
                searchResults.add(item);

            }
            model.addAttribute("allTodos", searchResults);
            model.addAttribute("newTodo", new TodoItem());

        }
        return "index";
    }

    @Override
    public void run(String... args) throws Exception {

    }
}











