package com.example.semana7.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ResponseFlightDTO {
    private Long id;

    private String aeropuerto;

    private String nroFlight;

    private Date hora_salida;

    private Date hora_llegada;

    private Integer asiento_dis;

}
