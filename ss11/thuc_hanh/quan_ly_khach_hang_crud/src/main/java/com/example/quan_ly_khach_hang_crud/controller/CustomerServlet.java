package com.example.quan_ly_khach_hang_crud.controller;

import com.example.quan_ly_khach_hang_crud.entity.Customer;
import com.example.quan_ly_khach_hang_crud.service.CustomerService;
import com.example.quan_ly_khach_hang_crud.service.CustomerServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "CustomerServlet", urlPatterns = "/customers")
public class CustomerServlet extends HttpServlet {
    private CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lấy Parameters (Dữ liệu request gửi đi) có name là "action".
        String action = req.getParameter("action");

        if (action == null){
            action = "";
        }
//        switch (action){
//            case "create":
//                createCustomer(req,resp);
//                break;
//            case "edit":
//                updateCustomer(req, resp);
//                break;
//            case "delete":
//                deleteCustomer(req, resp);
//                break;
//            default:
//                break;
//
//        }
    }

    private void createCustomer(HttpServletRequest req, HttpServletResponse resp){
        //Lấy dữ liệu được nhập vào từ form
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        int id = (int) (Math.random() * 1000);

        Customer customer = new Customer(id,name,email,address);
        customerService.save(customer);

        // Chuẩn bị chuyển sang trang create.jsp.
        RequestDispatcher dispatcher = req.getRequestDispatcher("customer/create.jsp");

        //Gửi thông báo thành công sang JSP
        req.setAttribute("message", "New customer was created");

        try {
            //Forward req sang create.jsp để hiển thị kết quả
            dispatcher.forward(req,resp);
        }catch (ServletException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private void updateCustomer(HttpServletRequest req, HttpServletResponse resp){
        int id = Integer.parseInt(req.getParameter("id")); // lấy id của cus cần sửa

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String address = req.getParameter("address"); // Lấy dữ liệu mới từ form.

        Customer customer = customerService.findById(id); //Tìm cus theo id
        RequestDispatcher dispatcher;

        // Nếu không tìm thấy Customer.
        if (customer == null){
            dispatcher = req.getRequestDispatcher("error-404.jsp"); //chuyển sang trang báo lỗi
        } else {
            // Cập nhật lại thông tin của Customer.
            customer.setName(name);
            customer.setEmail(email);
            customer.setAddress(address);
            customerService.update(id,customer); // Lưu lại cus đã cập nhật

            // Gửi Customer sang JSP để hiển thị
            req.setAttribute("customer", customer);
            // Gửi TB update thành công
            req.setAttribute("message", "Customer infomation was updated");
            // CHuyển sang trang edit.jsp
            dispatcher = req.getRequestDispatcher("customer/edit.jsp");
        }

        try {
            // Forward sang JSP tương ứng.
            dispatcher.forward(req,resp);
        }catch (ServletException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private void deleteCustomer(HttpServletRequest req, HttpServletResponse resp){
        int id = Integer.parseInt(req.getParameter("id")); // pick id cần xóa
        Customer customer = customerService.findById(id);
    }


}













