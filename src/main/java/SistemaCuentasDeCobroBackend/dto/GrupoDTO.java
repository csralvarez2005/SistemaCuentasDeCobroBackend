package SistemaCuentasDeCobroBackend.dto;

import java.util.Date;


public class GrupoDTO {
    private String codigoGrupo;
    private Long idHorario;
    private Long idNivel;
    private Long idPeriodoAcademico;
    private Long idPrograma;
    private Integer maximoEstudiante;
    private Integer minimoEstudiante;
    private String nombreGrupo;
    private String estado;
    private Date fechaRegistro;
    private Long idModulo;
    private Long idDocente;
    private String numeroModulo; // 🔹 Cambiado a String
    private Long idConfiguracionProgramacionAcade;
    private Date fechaActualizacion;

    public GrupoDTO() {}

    public GrupoDTO(String codigoGrupo, Long idHorario, Long idNivel, Long idPeriodoAcademico,
                    Long idPrograma, Integer maximoEstudiante, Integer minimoEstudiante,
                    String nombreGrupo, String estado, Date fechaRegistro, Long idModulo,
                    Long idDocente, String numeroModulo, Long idConfiguracionProgramacionAcade,
                    Date fechaActualizacion) {
        this.codigoGrupo = codigoGrupo;
        this.idHorario = idHorario;
        this.idNivel = idNivel;
        this.idPeriodoAcademico = idPeriodoAcademico;
        this.idPrograma = idPrograma;
        this.maximoEstudiante = maximoEstudiante;
        this.minimoEstudiante = minimoEstudiante;
        this.nombreGrupo = nombreGrupo;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
        this.idModulo = idModulo;
        this.idDocente = idDocente;
        this.numeroModulo = numeroModulo;
        this.idConfiguracionProgramacionAcade = idConfiguracionProgramacionAcade;
        this.fechaActualizacion = fechaActualizacion;
    }

    // Getters & Setters
    public String getCodigoGrupo() { return codigoGrupo; }
    public void setCodigoGrupo(String codigoGrupo) { this.codigoGrupo = codigoGrupo; }

    public Long getIdHorario() { return idHorario; }
    public void setIdHorario(Long idHorario) { this.idHorario = idHorario; }

    public Long getIdNivel() { return idNivel; }
    public void setIdNivel(Long idNivel) { this.idNivel = idNivel; }

    public Long getIdPeriodoAcademico() { return idPeriodoAcademico; }
    public void setIdPeriodoAcademico(Long idPeriodoAcademico) { this.idPeriodoAcademico = idPeriodoAcademico; }

    public Long getIdPrograma() { return idPrograma; }
    public void setIdPrograma(Long idPrograma) { this.idPrograma = idPrograma; }

    public Integer getMaximoEstudiante() { return maximoEstudiante; }
    public void setMaximoEstudiante(Integer maximoEstudiante) { this.maximoEstudiante = maximoEstudiante; }

    public Integer getMinimoEstudiante() { return minimoEstudiante; }
    public void setMinimoEstudiante(Integer minimoEstudiante) { this.minimoEstudiante = minimoEstudiante; }

    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Long getIdModulo() { return idModulo; }
    public void setIdModulo(Long idModulo) { this.idModulo = idModulo; }

    public Long getIdDocente() { return idDocente; }
    public void setIdDocente(Long idDocente) { this.idDocente = idDocente; }

    public String getNumeroModulo() { return numeroModulo; }
    public void setNumeroModulo(String numeroModulo) { this.numeroModulo = numeroModulo; }

    public Long getIdConfiguracionProgramacionAcade() { return idConfiguracionProgramacionAcade; }
    public void setIdConfiguracionProgramacionAcade(Long idConfiguracionProgramacionAcade) { this.idConfiguracionProgramacionAcade = idConfiguracionProgramacionAcade; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}