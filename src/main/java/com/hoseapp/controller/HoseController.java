package com.hoseapp.controller;

import com.hoseapp.service.HoseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequiredArgsConstructor
public class HoseController {

    private final HoseService hoseService;

    // Pagina inicial: lista todas as bitolas
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("allSizes", hoseService.getAllSizes());
        return "index";
    }

    // Busca por diametro interno (mm)
    @GetMapping("/search")
    public String search(@RequestParam BigDecimal mm, Model model) {
        model.addAttribute("result", hoseService.findByMm(mm));
        model.addAttribute("mm", mm);
        model.addAttribute("allSizes", hoseService.getAllSizes());
        return "index";
    }

    // Endpoint REST — retorna JSON
    @GetMapping("/api/search")
    @ResponseBody
    public Object apiSearch(@RequestParam BigDecimal mm) {
        return hoseService.findByMm(mm);
    }
}
