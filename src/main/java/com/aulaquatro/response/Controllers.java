package com.aulaquatro.response;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class Controllers {

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }

    @PostMapping("/resultado")
    public String resultado(@RequestParam String produto,
            @RequestParam float preco,
            @RequestParam int quantidade,
            // @RequestParam float total,
            Model model) {

        model.addAttribute("produto", produto);
        model.addAttribute("preco", preco);
        model.addAttribute("quantidade", quantidade);
        model.addAttribute("total", quantidade * preco);

        return "resultado";

    }

}
