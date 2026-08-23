package com.Nik308m.TriMind.AI.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    String get(){

    return "chat.html";
    }



}
