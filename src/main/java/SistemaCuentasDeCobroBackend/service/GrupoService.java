package SistemaCuentasDeCobroBackend.service;

import SistemaCuentasDeCobroBackend.dto.GrupoDTO;
import SistemaCuentasDeCobroBackend.dto.PaginacionResponse;



public interface GrupoService {
    PaginacionResponse<GrupoDTO> obtenerGruposPorEstado(String estado, Integer page, Integer size);
}
