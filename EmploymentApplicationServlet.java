package midterm.sms.controller;

/*
 * Syed Musa Shah, SID: 200637189
 * Purpose: Servlet controller to fetch values from the client-side employment application form.

 */

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import midterm.sms.model.EmploymentApplication;

@WebServlet("/submitApplication")
public class EmploymentApplicationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EmploymentApplicationServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        EmploymentApplication application = new EmploymentApplication();

        application.setFullName(request.getParameter("fullName"));
        application.setCurrentAddress(request.getParameter("currentAddress"));
        application.setContactNumber(request.getParameter("contactNumber"));
        application.setEmailAddress(request.getParameter("emailAddress"));
        application.setHighestEducation(request.getParameter("highestEducation"));
        application.setGender(request.getParameter("gender"));
        application.setDateAvailable(request.getParameter("dateAvailable"));
        application.setDesiredPosition(request.getParameter("desiredPosition"));
        application.setDesiredSalary(request.getParameter("desiredSalary"));
        application.setAuthorizedToWork(request.getParameter("authorizedToWork"));
        application.setRelativeInCompany(request.getParameter("relativeInCompany"));
        application.setExplanation(request.getParameter("explanation"));

        response.setContentType("text/html");

        java.io.PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Application Submitted</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Application Submitted Successfully</h2>");
        out.println("<p><strong>Full Name:</strong> " + application.getFullName() + "</p>");
        out.println("<p><strong>Contact Number:</strong> " + application.getContactNumber() + "</p>");
        out.println("<p><strong>Email Address:</strong> " + application.getEmailAddress() + "</p>");
        out.println("<p><strong>Date Available:</strong> " + application.getDateAvailable() + "</p>");
        out.println("<p><strong>Desired Salary:</strong> $" + application.getDesiredSalary() + "</p>");

        out.println("</body>");
        out.println("</html>");
    }
}