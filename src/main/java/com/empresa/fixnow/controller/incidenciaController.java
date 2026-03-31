package com.empresa.fixnow.controller;

import com.empresa.fixnow.model.incidencia;
import com.empresa.fixnow.service.incidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/incidencias")
public class incidenciaController {
    @Autowired
    private incidenciaService incidenciaServiceC;

    @GetMapping
    public List<incidencia> getIncidencias(){
        return incidenciaServiceC.mostrarIncidencia();
    }

    @GetMapping("/{id}")
    public incidencia getId(@PathVariable int id){
        return incidenciaServiceC.mostrarPorId(id);
    }

    @PostMapping
    public incidencia postIncidencias(@RequestBody incidencia incidenciaGuardada){
        return incidenciaServiceC.guardarIncidencia(incidenciaGuardada);
    }

    @DeleteMapping("/{id}")
    public String deleteIncidencias(@PathVariable int id){
        return incidenciaServiceC.eliminarIncidencia(id);
    }

    @PutMapping("/{id}")
    public incidencia putIncidencia(@PathVariable int id, @RequestBody incidencia incidenciaActualizada){
        incidenciaActualizada.setId(id);
        return incidenciaServiceC.actualizar(incidenciaActualizada);
    }

    @GetMapping("/tipoError/{errorX}")
    public List<incidencia> getError(@PathVariable String errorX){
        return incidenciaServiceC.mostrarPorTipo(errorX);
    }

}
