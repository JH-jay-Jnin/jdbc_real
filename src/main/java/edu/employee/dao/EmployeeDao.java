package edu.employee.dao;

import edu.employee.vo.EmployeeVO;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeDao {
    List<EmployeeVO> getEmployeesByDept(String deptTitle) throws SQLException;
    List<EmployeeVO> getEmployeesByJob(String jobName) throws SQLException;
    List<EmployeeVO> getEmployeesByEntYn(String entYn) throws SQLException;
    List<EmployeeVO> getAvgSalaryByDept() throws SQLException;
    int insertEmployee(EmployeeVO employee) throws SQLException;

}
