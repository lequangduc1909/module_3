package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Customer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/customers")
public class CustomerServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Customer> customerList = new ArrayList<>();
        customerList.add(new Customer("Lê Quang Đức", "2003-09-19", "Đà Nẵng", "nobi.png"));
        customerList.add(new Customer("Đặng Văn Lâm", "1993-03-15", "Moscow", "doraemon.png"));
        customerList.add(new Customer("Vũ Ngọc Chương", "1997-11-11", "Long Biên", "chaien.jpg"));
        customerList.add(new Customer("Suneo", "1995-12-12", "Tokyo", "Suneo_Honekawa.png"));

        req.setAttribute("customers", customerList);
        req.getRequestDispatcher("customer.jsp").forward(req,resp);
    }
}
