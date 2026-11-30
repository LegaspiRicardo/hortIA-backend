
package com.hortia.service;

import com.hortia.entity.Planta;
import com.hortia.exception.PlantaNoEncontradaException;
import com.hortia.repository.PlantaRepository;
import com.hortia.dto.PlantaRequest;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;
import java.util.List;

@Service
public class PlantaService {

    private final PlantaRepository plantaRepository;

    public PlantaService(PlantaRepository plantaRepository) {
        this.plantaRepository = plantaRepository;
    }

    public List<Planta> obtenerTodas() {
        return plantaRepository.findByActivaTrue();
    }

    public Planta obtenerPorId(Long id) {
        Planta planta = plantaRepository.findById(id).orElseThrow(()-> new PlantaNoEncontradaException(
            "No se encontró la planta con ID: " + id
        ));

        if(!Boolean.TRUE.equals(planta.getActiva())){
            throw new PlantaNoEncontradaException("La planta con ID " + "está inactiva :(");
        }
        return planta;
    }

    public List<Planta> obtenerPorCategoria(String categoria) {
        return plantaRepository.findByCategoriaAndActivaTrue(categoria);
    }

    public List<Planta> buscarPorNombre(String nombre) {
        return plantaRepository.findByNombreContainingIgnoreCaseAndActivaTrue(nombre);
    }

    public List<Planta> obtenerPorCategoriaYDificultad(String categoria, String dificultad) {
        return plantaRepository.findByCategoriaAndDificultadAndActivaTrue(categoria, dificultad);
    }

    public List<Planta> buscarConFiltros(
            String nombre,
            String categoria,
            String dificultad) {
        return plantaRepository.buscarConFiltros(
                normalizarFiltro(nombre),
                normalizarFiltro(categoria),
                validarDificultad(dificultad));
    }

    public Page<Planta> obtenerTodasPaginadas(Pageable pageable) {
        return plantaRepository.findByActivaTrue(pageable);
    }

    public Page<Planta> buscarConFiltrosPaginados(
            String nombre,
            String categoria,
            String dificultad,
            Pageable pageable) {
        return plantaRepository.buscarConFiltrosPaginados(
                normalizarFiltro(nombre),
                normalizarFiltro(categoria),
                validarDificultad(dificultad),
                pageable);
    }

    private String normalizarFiltro(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private String validarDificultad(String dificultad) {
        String valor = normalizarFiltro(dificultad);

        if (valor == null) {
            return null;
        }

        valor = valor.toLowerCase(Locale.ROOT);

        if (!List.of("facil", "media", "dificil").contains(valor)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La dificultad ingresada no existe xd");
        }
        return valor;
    }



    public Planta crear(PlantaRequest request) {
        Planta planta = new Planta();

        planta.setNombre(request.getNombre());
        planta.setNombreCientifico(request.getNombreCientifico());
        planta.setCategoria(request.getCategoria());
        planta.setDescripcion(request.getDescripcion());
        planta.setDificultad(request.getDificultad());
        planta.setImagen(request.getImagen());
        planta.setDiasGerminacion(request.getDiasGerminacion());
        planta.setDiasCosecha(request.getDiasCosecha());
        planta.setTemperaturaMin(request.getTemperaturaMin());
        planta.setTemperaturaMax(request.getTemperaturaMax());
        planta.setRiegoRecomendado(request.getRiegoRecomendado());
        planta.setLuzRecomendada(request.getLuzRecomendada());
        planta.setTipoSuelo(request.getTipoSuelo());
        planta.setLitros(request.getLitros());
        planta.setTemporada(request.getTemporada());
        planta.setApiExterna(request.getApiExterna());
        planta.setActiva(true);

        return plantaRepository.save(planta);
    }


    public Planta actualizar(Long id, PlantaRequest request){
        Planta planta = obtenerPorId(id);

        planta.setNombre(request.getNombre());
        planta.setNombreCientifico(request.getNombreCientifico());
        planta.setCategoria(request.getCategoria());
        planta.setDescripcion(request.getDescripcion());
        planta.setDificultad(request.getDificultad());
        planta.setImagen(request.getImagen());
        planta.setDiasGerminacion(request.getDiasGerminacion());
        planta.setDiasCosecha(request.getDiasCosecha());
        planta.setTemperaturaMin(request.getTemperaturaMin());
        planta.setTemperaturaMax(request.getTemperaturaMax());
        planta.setRiegoRecomendado(request.getRiegoRecomendado());
        planta.setLuzRecomendada(request.getLuzRecomendada());
        planta.setTipoSuelo(request.getTipoSuelo());
        planta.setLitros(request.getLitros());
        planta.setTemporada(request.getTemporada());
        planta.setApiExterna(request.getApiExterna());

        return plantaRepository.save(planta);
    }

    public void eliminar(Long id){
        Planta planta = obtenerPorId(id);
        planta.setActiva(false);
        plantaRepository.save(planta);
    }


    public Planta reactivar(Long id){
        Planta planta = plantaRepository.findById(id).orElseThrow(()->new PlantaNoEncontradaException("No se encontró la planta con ID " + id));

        if(Boolean.TRUE.equals(planta.getActiva())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La planta con ID " + id + " ya está activa");
        }

        planta.setActiva(true);

        return plantaRepository.save(planta);

    }



}
