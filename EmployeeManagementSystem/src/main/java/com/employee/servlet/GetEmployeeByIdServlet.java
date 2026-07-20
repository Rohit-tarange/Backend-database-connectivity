package com.employee.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

/**
 * Servlet implementation class GetEmployeeByIdServlet
 */
@WebServlet("/GetEmployeeByIdServlet")
public class GetEmployeeByIdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeDAO employeeDAO =new EmployeeDAO();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetEmployeeByIdServlet() {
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
		int id =Integer.parseInt(request.getParameter("id"));
        Employee employee = employeeDAO.getEmployeeById(id);
        response.setContentType("application/json");
        PrintWriter out =response.getWriter();

        if (employee != null) {
            out.print("{");
            out.print( "\"id\":" + employee.getId() +",");
            out.print("\"name\":\"" +employee.getName() +"\",");
            out.print("\"email\":\"" +employee.getEmail() +"\",");
            out.print("\"department\":\"" +employee.getDepartment() +"\",");
            out.print("\"salary\":" +employee.getSalary());
            out.print("}");
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.print("{\"message\":\"Employee not found\"}");
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
