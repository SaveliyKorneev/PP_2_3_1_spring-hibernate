package ru.korneev.crud.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.korneev.crud.models.User;
import ru.korneev.crud.servismpl.UserService;

import javax.validation.Valid;

@Controller
@RequestMapping("/users")
public class UserController {

    private UserService userServiceMpl;

    @Autowired
    public UserController(UserService userServiceMpl) {
        this.userServiceMpl = userServiceMpl;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("people", userServiceMpl.index());
        return "users/index";
    }


    @GetMapping("/show")
    public String show(@RequestParam("id") Integer id, Model model) {
        User user = userServiceMpl.show(id);
        if (user == null) {
            model.addAttribute("errorMessage", "User not found with id: " + id);
            return "redirect:/users";
        }
        model.addAttribute("user", userServiceMpl.show(id));
        return "users/show";
    }


    @GetMapping("/new")
    public String newUser(@ModelAttribute("user") User user) {
        return "users/new";
    }


    @PostMapping()
    public String create(@ModelAttribute("user") @Valid User user,
                         BindingResult bindingResult,Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("user", user);
            return "users/new";
        }

        userServiceMpl.save(user);
        return "redirect:/users";
    }


    @GetMapping("/edit")
    public String edit(@RequestParam("id") Integer id, Model model) {
        User user = userServiceMpl.show(id);
        if (user == null) {
            model.addAttribute("errorMessage", "User not found with id: " + id);
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "users/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("user") @Valid User user,
                         BindingResult bindingResult, @RequestParam("id") Integer id) {
        if (bindingResult.hasErrors())
            return "users/edit";

        userServiceMpl.update(id, user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        userServiceMpl.delete(id);
        return "redirect:/users";
    }
}
