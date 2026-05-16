package com.example.semana7.service;


import com.example.semana7.dto.RequestFlightDTO;
import com.example.semana7.dto.ResponseFlightDTO;
import com.example.semana7.model.Flight;
import com.example.semana7.repository.FlightRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {
    private final FlightRepository flightRepository;
    private final ModelMapper modelMapper;

    public FlightService(FlightRepository flightRepository,
                         ModelMapper modelMapper) {

        this.flightRepository = flightRepository;
        this.modelMapper = modelMapper;
    }


    public ResponseFlightDTO create(RequestFlightDTO dto) {
        // Validar hora_salida < hora_llegada
        if (!dto.getHora_salida().before(dto.getHora_llegada())) {
            throw new RuntimeException("Hora de salida debe ser anterior a la de llegada");
        }
        // Validar nroFlight único
        if (flightRepository.findByNroFlight(dto.getNroFlight()).isPresent()) {
            throw new RuntimeException("Número de vuelo ya existe");
        }

        Flight flight = modelMapper.map(dto, Flight.class);
        flight = flightRepository.save(flight);
        return modelMapper.map(flight, ResponseFlightDTO.class);
    }

    public List<ResponseFlightDTO> search(String nroFlight, String aeropuerto,
                                          Date hora_salida, Date hora_llegada) {
        List<Flight> flights = flightRepository.findAll();

        return flights.stream()
                .filter(f -> nroFlight == null || f.getNroFlight().contains(nroFlight))
                .filter(f -> aeropuerto == null || f.getAeropuerto().contains(aeropuerto))
                .filter(f -> hora_salida == null || !f.getHora_salida().before(hora_salida))
                .filter(f -> hora_llegada == null || !f.getHora_llegada().after(hora_llegada))
                .map(f -> modelMapper.map(f, ResponseFlightDTO.class))
                .collect(Collectors.toList());
    }
}
