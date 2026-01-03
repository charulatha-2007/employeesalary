package ViewSalary;

import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class viewSalary
 */
@WebServlet("/viewSalary")
public class viewSalary extends HttpServlet {
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        int empId = Integer.parseInt(request.getParameter("empId"));

	        String empName = "";
	        double salary = 0;

	        // Simulated database with if statements
	        if(empId == 101) {
	            empName = "Alice";
	            salary = 50000.00;
	        } else if(empId == 102) {
	            empName = "Bob";
	            salary = 60000.50;
	        } else if(empId == 103) {
	            empName = "Charlie";
	            salary = 55000.75;
	        }

	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        out.println("<html><body>");
	        if(empName.equals("")) {
	            out.println("<h3>Employee ID not found!</h3>");
	        } else {
	            out.println("<h3>Employee Name: " + empName + "</h3>");
	            out.println("<h3>Salary: ₹" + salary + "</h3>");
	        }
	        out.println("<br><a href='employeeSalary.html'>Check Another Employee</a>");
	        out.println("</body></html>");
	    }
	}