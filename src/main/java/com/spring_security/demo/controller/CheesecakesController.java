package com.spring_security.demo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CheesecakesController {

    List<String> pedidos = new ArrayList<>(List.of("p1", "p2", "p3", "p4"));
    Map<Integer, String> sabores = new HashMap<>(Map.of(
            1, "Vainilla",
            2, "Chocolate",
            3, "Fresa",
            4, "Menta"
    ));

    @GetMapping("/api/menu")
    public Map<Integer, String> getMenu() {
        return sabores;
    }

    @GetMapping("/api/menu/{id}")
    public String getSabor(@PathVariable("id") Integer id) {
        return sabores.get(id);
    }

    @PostMapping("/api/menu")
    public void addSabor(@RequestBody String sabor) {
        sabores.put(sabores.size() + 1 , sabor);
    }

    @GetMapping("/api/orders")
    public List<String> getOrders() {
        return pedidos;
    }



}
