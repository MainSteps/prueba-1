package com.empresa.fixnow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class incidencia {

    private int id;
    private String nombre;
    private String tipoEvento;
    private String fechaRealizacion;
    private String ubicacion;
    private int capacidadParticipantes;

}
