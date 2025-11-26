package com.codegym.apod.controller;

import com.codegym.apod.model.Comment;
import com.codegym.apod.service.ICommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ApodController {

    @Autowired
    private ICommentService commentService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("comment", new Comment());
        model.addAttribute("comments", commentService.findToday());
        return "/index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Comment comment) {
        commentService.save(comment);
        return "redirect:/";
    }

    @PostMapping("/like/{id}")
    public String like(@PathVariable("id") int id) {
        commentService.like(id);
        return "redirect:/";
    }
}
