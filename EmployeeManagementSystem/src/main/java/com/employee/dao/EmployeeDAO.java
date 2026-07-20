package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.employee.connection.DBConnection;
import com.employee.model.Employee;

public class EmployeeDAO {

    // ================= CREATE =================

    public boolean addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employees " +
                "(name, email, department, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ================= READ ALL =================

    public List<Employee> getAllEmployees() {

        List<Employee> employeeList = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Employee employee = new Employee();

                employee.setId(resultSet.getInt("id"));
                employee.setName(resultSet.getString("name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setDepartment(resultSet.getString("department"));
                employee.setSalary(resultSet.getDouble("salary"));
                employeeList.add(employee);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return employeeList;
    }


    // ================= READ BY ID =================

    public Employee getEmployeeById(int id) {

        Employee employee = null;

        String sql = "SELECT * FROM employees WHERE id = ?";

        try (
                Connection connection =DBConnection.getConnection();
                PreparedStatement statement =connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                employee =new Employee();

                employee.setId(resultSet.getInt("id"));
                employee.setName(resultSet.getString("name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setDepartment(resultSet.getString("department"));
                employee.setSalary(resultSet.getDouble("salary"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return employee;
    }


    // ================= UPDATE =================

    public boolean updateEmployee(Employee employee) {

        String sql =
                "UPDATE employees SET " +
                "name = ?, email = ?, " +
                "department = ?, salary = ? " +
                "WHERE id = ?";

        try (
                Connection connection =DBConnection.getConnection();
                PreparedStatement statement =connection.prepareStatement(sql)
        ) {

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            statement.setInt(5, employee.getId());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ================= DELETE =================

    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id = ?";

        try (
                Connection connection =DBConnection.getConnection();
                PreparedStatement statement =connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);
            int rowsAffected =statement.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}
