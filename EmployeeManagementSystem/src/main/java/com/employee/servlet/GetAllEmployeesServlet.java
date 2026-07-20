package com.employee.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

/**
 * Servlet implementation class GetAllEmployeesServlet
 */
@WebServlet("/GetAllEmployeesServlet")
public class GetAllEmployeesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeDAO employeeDAO = new EmployeeDAO();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetAllEmployeesServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		List<Employee> employees =employeeDAO.getAllEmployees();
        response.setContentType( "application/json");
        PrintWriter out =response.getWriter();
        out.print("[");

        for (int i = 0;i < employees.size();i++) {

            Employee employee =employees.get(i);
            out.print("{");
            out.print("\"id\":" + employee.getId() + ",");
            out.print("\"name\":\"" +employee.getName() +"\",");
            out.print("\"email\":\"" +employee.getEmail() +"\",");
            out.print("\"department\":\"" +employee.getDepartment() +"\",");
            out.print( "\"salary\":" +employee.getSalary());
            out.print("}");

            if (i < employees.size() - 1) {
                out.print(",");
            }
        }


        out.print("]");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
