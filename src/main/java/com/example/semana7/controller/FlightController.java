package com.example.semana7.controller;

import com.example.semana7.dto.RequestFlightDTO;
import com.example.semana7.dto.ResponseFlightDTO;
import com.example.semana7.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;
    public FlightController(FlightService flightService){
        this.flightService = flightService;
    }

    @PreAuthorize("permitAll()")
    @PostMapping
    public ResponseEntity<ResponseFlightDTO> create (@Valid @RequestBody RequestFlightDTO requestFlightDTO){
        ResponseFlightDTO response = flightService.create(requestFlightDTO);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/search")
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<ResponseFlightDTO>>  search (@RequestParam(required = false) String nroFlight,
                                                            @RequestParam(required = false) String aeropuerto,
                                                            @RequestParam(required = false) String hora_llegada,
                                                            @RequestParam(required = false) String hora_salida){
        List<ResponseFlightDTO> responseFlightDTO = flightService.search(
                nroFlight,
                aeropuerto,
                StringUtils.hasText(hora_salida) ? Date.from(Instant.parse(hora_salida)):null,
                StringUtils.hasText(hora_llegada) ? Date.from(Instant.parse(hora_llegada)): null);
        return ResponseEntity.ok(responseFlightDTO);
    }

}

//EN EL LAB2, RESERVAR VUELO
//https://github.com/CS2031-DBP/cs2031-2026-1-week05-lab02/blob/main/src/main/java/org/week05lab01/inventory/events/InventoryUpdateEvent.java
// POST
//      GET


// EMAIL DE CONFIRMACION , TRANSACCIONES
//EventListener -> Transacciones
/*
@TransactionalEventListener(phase = )

En orderdetail
@Transaction

Crear evento transaccional que se asincronico y cada que reserves un vuelo genere el evento, y un archivo de tipo 
 */

