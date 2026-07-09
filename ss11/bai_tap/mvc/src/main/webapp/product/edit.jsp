<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.productmanager.model.Product"%>

<%
    Product product = (Product) request.getAttribute("product");
%>

<html>
<head>
    <title>Sửa sản phẩm</title>
</head>
<body>

<h2>SỬA SẢN PHẨM</h2>

<form action="/products?action=edit" method="post">

    <input type="hidden" name="id" value="<%=product.getId()%>">

    Tên:<br>
    <input type="text" name="name" value="<%=product.getName()%>"><br><br>

    Giá:<br>
    <input type="number" step="0.01"
           name="price"
           value="<%=product.getPrice()%>"><br><br>

    Mô tả:<br>
    <input type="text"
           name="description"
           value="<%=product.getDescription()%>"><br><br>

    Nhà sản xuất:<br>
    <input type="text"
           name="manufacturer"
           value="<%=product.getManufacturer()%>"><br><br>

    <input type="submit" value="Cập nhật">

</form>

<br>

<a href="/products">Quay lại</a>

</body>
</html>