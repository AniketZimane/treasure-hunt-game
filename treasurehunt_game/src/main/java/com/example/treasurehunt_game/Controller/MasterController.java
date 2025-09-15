package com.example.treasurehunt_game.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MasterController {
    @GetMapping("/final")
    public String getFinalPuzzle(Model model)
    {
        return "finalPuzzle";
    }
}
