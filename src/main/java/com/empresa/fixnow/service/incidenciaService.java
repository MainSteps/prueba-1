package com.empresa.fixnow.service;

import com.empresa.fixnow.model.incidencia;
import com.empresa.fixnow.repository.incidenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class incidenciaService {

    @Autowired
    private incidenciaRepository incidenciaRepositoryS;

    public List<incidencia> mostrarIncidencia(){
        return incidenciaRepositoryS.consultarIncidencias();
    }

    public incidencia mostrarPorId(int id){
        return incidenciaRepositoryS.consultarId(id);
    }

    public incidencia guardarIncidencia(incidencia incidenciaNueva){
        return incidenciaRepositoryS.guardar(incidenciaNueva);
    }

    public String eliminarIncidencia(int id){
        return incidenciaRepositoryS.eliminar(id);
    }

    public incidencia actualizar(incidencia incidenciaActual){
        return incidenciaRepositoryS.actualizar(incidenciaActual);
    }

    public List<incidencia> mostrarPorTipo(String errorBuscado){
        return incidenciaRepositoryS.buscarPorTipo(errorBuscado);
    }
}
