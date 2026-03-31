package com.empresa.fixnow.repository;

import com.empresa.fixnow.model.incidencia;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class incidenciaRepository {

    private List<incidencia> listaIncidencias = new ArrayList<>();

    public incidenciaRepository(){

        listaIncidencias.add(new incidencia(1 , "Diego",  "bug", "12-06-2020", "Santiago", 3));
        listaIncidencias.add(new incidencia(2, "Matias", "base de datos", "05-10-2024", "Lima", 2));
        listaIncidencias.add(new incidencia(3, "Michel", "bug", "30-11-2021", "Buenos Aires", 5));

    }

    public List<incidencia> consultarIncidencias(){
        return listaIncidencias;
    }

    public incidencia consultarId(int id){
        for(incidencia incidenciaI : listaIncidencias){
            if (incidenciaI.getId()==id){
                return incidenciaI;
            }
        }
        return null;
    }

    public incidencia guardar(incidencia incidenciaI){
        listaIncidencias.add(incidenciaI);
        return incidenciaI;
    }

    public String eliminar(int id){
        for(int i=0; i<listaIncidencias.size(); i ++){
            if (listaIncidencias.get(i).getId()==id){
                listaIncidencias.remove(i);
                return "Libro eliminado correctamente";
            }
        }
        return "Libro no encontrado";
    }

    public incidencia actualizar(incidencia incidenciaActualizada){
        for (int i=0; i<listaIncidencias.size(); i ++){
            if (listaIncidencias.get(i).getId()==incidenciaActualizada.getId()){
                listaIncidencias.set(i , incidenciaActualizada);
                return incidenciaActualizada;
            }
        }
        return null;
    }

    public List<incidencia> buscarPorTipo(String error){
        List<incidencia> erroresEncontrados = new ArrayList<>();
        for (incidencia incidenciaI : listaIncidencias){
            if (incidenciaI.getTipoEvento().equalsIgnoreCase(error)){
                erroresEncontrados.add(incidenciaI);
            }
        }
        return erroresEncontrados;
    }

}
