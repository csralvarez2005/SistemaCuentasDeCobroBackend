package SistemaCuentasDeCobroBackend.service.impl;

import SistemaCuentasDeCobroBackend.dto.GrupoDTO;
import SistemaCuentasDeCobroBackend.dto.PaginacionResponse;
import SistemaCuentasDeCobroBackend.repository.GrupoRepository;
import SistemaCuentasDeCobroBackend.service.GrupoService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class GrupoServiceImpl implements GrupoService {

    private final GrupoRepository grupoRepository;

    public GrupoServiceImpl(GrupoRepository grupoRepository) {
        this.grupoRepository = grupoRepository;
    }

    @Override
    public PaginacionResponse<GrupoDTO> obtenerGruposPorEstado(String estado, Integer page, Integer size) {
        List<Object[]> resultados = grupoRepository.findByEstado(estado, page, size);

        // Convertir resultados a DTO
        List<GrupoDTO> grupos = resultados.stream()
                .map(r -> new GrupoDTO(
                        (String) r[0],  // codigoGrupo
                        r[1] != null ? ((Number) r[1]).longValue() : null, // idHorario
                        r[2] != null ? ((Number) r[2]).longValue() : null, // idNivel
                        r[3] != null ? ((Number) r[3]).longValue() : null, // idPeriodoAcademico
                        r[4] != null ? ((Number) r[4]).longValue() : null, // idPrograma
                        r[5] != null ? ((Number) r[5]).intValue() : null,  // maximoEstudiante
                        r[6] != null ? ((Number) r[6]).intValue() : null,  // minimoEstudiante
                        (String) r[7],  // nombreGrupo
                        (String) r[8],  // estado
                        (Date) r[9],    // fechaRegistro
                        r[10] != null ? ((Number) r[10]).longValue() : null, // idModulo
                        r[11] != null ? ((Number) r[11]).longValue() : null, // idDocente
                        r[12] != null ? String.valueOf(r[12]) : null,        // numeroModulo
                        r[13] != null ? ((Number) r[13]).longValue() : null, // idConfiguracionProgramacionAcade
                        (Date) r[14]    // fechaActualizacion
                ))
                .toList();

        // Total de registros
        long totalElements = grupoRepository.countByEstado(estado);
        int totalPages = (size != null && size > 0)
                ? (int) Math.ceil((double) totalElements / size)
                : 1;

        return new PaginacionResponse<>(
                grupos,
                totalElements,
                totalPages,
                page != null ? page : 0,
                size != null ? size : grupos.size()
        );
    }
}


