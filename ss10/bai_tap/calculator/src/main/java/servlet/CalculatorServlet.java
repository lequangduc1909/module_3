package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Calculator;

import java.io.IOException;

@WebServlet("/calculate")
public class CalculatorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        double first =
                Double.parseDouble(req.getParameter("first"));

        double second =
                Double.parseDouble(req.getParameter("second"));

        String operator =
                req.getParameter("operator");

        try {

            double result =
                    Calculator.calculate(first, second, operator);

            req.setAttribute("first", first);
            req.setAttribute("second", second);
            req.setAttribute("operator", operator);
            req.setAttribute("result", result);

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
        }
        req.getRequestDispatcher("result.jsp")
                .forward(req, resp);
    }
}