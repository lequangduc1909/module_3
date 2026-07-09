<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.productmanager.model.Product"%>

<%
    Product product = (Product) request.getAttribute("product");
%>

<html>
<head>
    <title>Chi tiết sản phẩm</title>
</head>
<body>

<h2>CHI TIẾT SẢN PHẨM</h2>

<p><b>ID:</b> <%=product.getId()%></p>

<p><b>Tên:</b> <%=product.getName()%></p>

<p><b>Giá:</b> <%=product.getPrice()%></p>

<p><b>Mô tả:</b> <%=product.getDescription()%></p>

<p><b>Nhà sản xuất:</b> <%=product.getManufacturer()%></p>

<br>

<a href="/products">Quay lại danh sách</a>

</body>
</html>