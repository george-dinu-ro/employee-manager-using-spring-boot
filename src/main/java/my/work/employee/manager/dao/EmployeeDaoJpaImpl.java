package my.work.employee.manager.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import my.work.employee.manager.entity.EmployeeEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class EmployeeDaoJpaImpl implements EmployeeDao {

    @PersistenceContext
    private final EntityManager em;

    @Override
    public List<EmployeeEntity> findAll() {
        var query = em.createQuery("from EmployeeEntity", EmployeeEntity.class);
        return query.getResultList();
    }

}
