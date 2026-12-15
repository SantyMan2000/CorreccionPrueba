package ec.edu.uce.pa.grupo.u2.vehiculos.infraestructure.persistence.repository;

import ec.edu.uce.pa.grupo.u2.vehiculos.domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    private EntityManager entityManager;

    @Override
    public void insertar(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }

}
