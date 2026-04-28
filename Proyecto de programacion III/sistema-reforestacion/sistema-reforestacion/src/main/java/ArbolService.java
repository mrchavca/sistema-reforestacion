/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author renmo
 */
package com.reforestacion.sistema.service;

import com.reforestacion.sistema.model.Arbol;
import com.reforestacion.sistema.repository.ArbolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ArbolService {
    


    private final ArbolRepository repo;

    public ArbolService(ArbolRepository repo) {
        this.repo = repo;
    }

    public void guardar(Arbol a) {
        repo.save(a);
    }

    public List<Arbol> listar() {
        return repo.findAll();
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    public void actualizar(Long id, Arbol nuevo) {
        Arbol a = repo.findById(id).orElseThrow();
        a.setNombreVoluntario(nuevo.getNombreVoluntario());
        a.setTipoArbol(nuevo.getTipoArbol());
        a.setUbicacion(nuevo.getUbicacion());
        a.setCantidad(nuevo.getCantidad());
        repo.save(a);
    }

    // REPORTES
    public int total() {
        return repo.findAll().stream().mapToInt(Arbol::getCantidad).sum();
    }

    public double promedio() {
        List<Arbol> lista = repo.findAll();
        if (lista.isEmpty()) return 0;
        return (double) total() / lista.size();
    }

    public Arbol mayor() {
        return repo.findAll().stream()
                .max((a, b) -> Integer.compare(a.getCantidad(), b.getCantidad()))
                .orElse(null);
    }
}