package ru.korneev.crud.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.korneev.crud.dao.UserDAO;
import ru.korneev.crud.models.User;
import ru.korneev.crud.servismpl.UserServisMpl;

import javax.validation.Valid;

@Controller
@RequestMapping("/users")
public class HomeControllers {

    private UserServisMpl userServisMpl;

    @Autowired
    public HomeControllers(UserServisMpl userServisMpl) {
        this.userServisMpl = userServisMpl;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("people", userServisMpl.index());
        return "users/index";
    }


    @GetMapping("/show")
    public String show(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userServisMpl.show(id));
        return "users/show";
    }


    @GetMapping("/new")
    public String newUser(@ModelAttribute("user") User user) {
        return "users/new";
    }


    @PostMapping()
    public String create(@ModelAttribute("user") @Valid User user,
                         BindingResult bindingResult) {

        if (bindingResult.hasErrors())
            return "users/new";

        userServisMpl.save(user);
        return "redirect:/users";
    }


    @GetMapping("/edit")
    public String edit(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userServisMpl.show(id));
        return "users/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("user") @Valid User user,
                         BindingResult bindingResult, @RequestParam("id") int id) {
        if (bindingResult.hasErrors())
            return "users/edit";

        userServisMpl.update(id, user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        userServisMpl.delete(id);
        return "redirect:/users";
    }
}
