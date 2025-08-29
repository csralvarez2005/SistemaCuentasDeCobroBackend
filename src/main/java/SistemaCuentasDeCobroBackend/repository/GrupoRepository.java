package SistemaCuentasDeCobroBackend.repository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GrupoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> findByEstado(String estado, Integer page, Integer size) {
        String baseSql = "SELECT g.codigo_grupo, g.id_horario, g.id_nivel, g.id_periodo_academico, " +
                "g.id_programa, g.maximo_estudiante, g.minimo_estudiante, g.nombre_grupo, " +
                "g.estado, g.fecha_registro, g.id_modulo, g.id_docente, g.numero_modulo, " +
                "g.id_configuracion_programacion_acade, g.fecha_actualizacion " +
                "FROM grupo g WHERE g.estado = :estado ORDER BY g.codigo_grupo";


        if (page != null && size != null) {
            baseSql += " OFFSET :offset ROWS FETCH NEXT :size ROWS ONLY";
        }

        Query query = entityManager.createNativeQuery(baseSql)
                .setParameter("estado", estado);

        if (page != null && size != null) {
            int offset = page * size;
            query.setParameter("offset", offset);
            query.setParameter("size", size);
        }

        return query.getResultList();
    }
    public long countByEstado(String estado) {
        String sql = "SELECT COUNT(*) FROM grupo g WHERE g.estado = :estado";
        Query query = entityManager.createNativeQuery(sql)
                .setParameter("estado", estado);
        return ((Number) query.getSingleResult()).longValue();
    }
}