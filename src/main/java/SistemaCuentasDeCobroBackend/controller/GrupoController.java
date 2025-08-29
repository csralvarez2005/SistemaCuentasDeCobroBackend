package SistemaCuentasDeCobroBackend.controller;


import SistemaCuentasDeCobroBackend.dto.GrupoDTO;
import SistemaCuentasDeCobroBackend.dto.PaginacionResponse;
import SistemaCuentasDeCobroBackend.service.GrupoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    private final GrupoService grupoService;

    public GrupoController(GrupoService grupoService) {
        this.grupoService = grupoService;
    }

    @GetMapping
    public PaginacionResponse<GrupoDTO> obtenerGrupos(
            @RequestParam String estado,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        return grupoService.obtenerGruposPorEstado(estado, page, size);
    }
}