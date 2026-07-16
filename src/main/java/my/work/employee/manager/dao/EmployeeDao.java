package my.work.employee.manager.dao;

import my.work.employee.manager.entity.EmployeeEntity;

import java.util.List;

public interface EmployeeDao {

    List<EmployeeEntity> findAll();

}
