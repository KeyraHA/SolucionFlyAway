package com.example.semana7.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class RequestFlightDTO {

        @NotBlank
        private String aeropuerto;

        @NotBlank
        @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$")
        private String nroFlight;

        @NotNull
        private Date hora_salida;

        @NotNull
        private Date hora_llegada;

        @NotNull
        @Min(0)
        private Integer asiento_dis;
}