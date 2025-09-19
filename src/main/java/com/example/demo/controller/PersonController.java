package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/persons")
@Slf4j
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        log.info("Fetching all persons");
        model.addAttribute("persons", service.findAll());
        return "list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("person", new Person());
        return "form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute Person person,
                       BindingResult result) {
        if (result.hasErrors()) {
            log.warn("Validation failed for person: {}", person);
            return "form";
        }
        service.save(person);
        log.info("Saved person: {}", person);
        return "redirect:/persons";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        log.info("Deleted person with id {}", id);
        return "redirect:/persons";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("person", service.findById(id));
        return "form";
    }

    @GetMapping("/test-error")
    public String testError() {
        throw new RuntimeException("This is a test exception!");
    }
}
