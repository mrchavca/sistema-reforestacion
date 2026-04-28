/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.reforestacion.sistema.controller;

/**
 *
 * @author renmo
 */

import com.reforestacion.sistema.model.Arbol;
import com.reforestacion.sistema.service.ArbolService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/arboles")
@CrossOrigin
public class ArbolController {
    

    private final ArbolService service;

    public ArbolController(ArbolService service) {
        this.service = service;
    }

    // 🔹 LISTAR
    @GetMapping
    public List<Arbol> listar() {
        return service.listar();
    }

    // 🔹 GUARDAR
    @PostMapping
    public void guardar(@RequestBody Arbol a) {
        service.guardar(a);
    }

    // 🔹 ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // 🔹 ACTUALIZAR
    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody Arbol a) {
        service.actualizar(id, a);
    }
}
