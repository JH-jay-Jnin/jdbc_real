package edu.employee.dao;

import edu.common.JDBCUtil;
import edu.employee.vo.EmployeeVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {

    private Connection conn = JDBCUtil.getConnection();

    private String EMP_BY_DEPT = "SELECT e.EMP_NAME, d.DEPT_TITLE, j.JOB_NAME, e.BONUS, e.ENT_YN FROM employee e LEFT JOIN department d ON e.DEPT_CODE = d.DEPT_ID LEFT JOIN job j ON e.JOB_CODE = j.JOB_CODE WHERE d.DEPT_TITLE = ?";
    private String EMP_BY_JOB = "SELECT e.EMP_NAME, d.DEPT_TITLE, j.JOB_NAME, e.SALARY, e.ENT_YN FROM employee e LEFT JOIN job j ON e.JOB_CODE = j.JOB_CODE LEFT JOIN department d ON e.DEPT_CODE = d.DEPT_ID WHERE j.JOB_NAME = ?";
    private String EMP_BY_ENT_YN = "SELECT e.EMP_NAME, d.DEPT_TITLE, j.JOB_NAME, e.SALARY FROM employee e LEFT JOIN department d ON e.DEPT_CODE = d.DEPT_ID LEFT JOIN job j ON e.JOB_CODE = j.JOB_CODE WHERE e.ENT_YN = ?";
    private String AVG_SAL_BY_DEPT = "SELECT d.DEPT_TITLE, COUNT(*) AS employeeCount, ROUND(AVG(e.SALARY)) AS avgSalary FROM employee e LEFT JOIN department d ON e.DEPT_CODE = d.DEPT_ID GROUP BY d.DEPT_TITLE";
    private String EMP_INSERT = "INSERT INTO EMPLOYEE (EMP_ID, EMP_NAME, EMP_NO, EMAIL, PHONE, DEPT_CODE, JOB_CODE, SAL_LEVEL, SALARY, BONUS, MANAGER_ID, HIRE_DATE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    @Override
    public List<EmployeeVO> getEmployeesByDept(String deptTitle) throws SQLException {
        List<EmployeeVO> list = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(EMP_BY_DEPT)) {
            pstmt.setString(1, deptTitle);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setBonus(rs.getString("BONUS"));
                vo.setEntYn(rs.getString("ENT_YN"));
                list.add(vo);
            }
        }
        return list;
    }

    @Override
    public List<EmployeeVO> getEmployeesByJob(String jobName) throws SQLException {
        List<EmployeeVO> list = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(EMP_BY_JOB)) {
            pstmt.setString(1, jobName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setSalary(rs.getInt("SALARY"));
                vo.setEntYn(rs.getString("ENT_YN"));
                list.add(vo);
            }
        }
        return list;
    }

    @Override
    public List<EmployeeVO> getEmployeesByEntYn(String entYn) throws SQLException {
        List<EmployeeVO> list = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(EMP_BY_ENT_YN)) {
            pstmt.setString(1, entYn);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setSalary(rs.getInt("SALARY"));
                list.add(vo);
            }
        }
        return list;
    }

    @Override
    public List<EmployeeVO> getAvgSalaryByDept() throws SQLException {
        List<EmployeeVO> list = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(AVG_SAL_BY_DEPT)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setEmployeeCount(rs.getInt("employeeCount"));
                vo.setAvgSalary(rs.getDouble("avgSalary"));
                list.add(vo);
            }
        }
        return list;
    }

    @Override
    public int insertEmployee(EmployeeVO employee) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(EMP_INSERT)) {
            pstmt.setString(1, employee.getEmpId());
            pstmt.setString(2, employee.getEmpName());
            pstmt.setString(3, employee.getEmpNo());
            pstmt.setString(4, employee.getPhone());
            pstmt.setString(5, employee.getDeptTitle());
            pstmt.setString(6, employee.getJobName());
            pstmt.setInt(7, employee.getSalary());
            return pstmt.executeUpdate();
        }
    }
}