<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Thêm sản phẩm</title>
</head>
<body>

<h2>THÊM SẢN PHẨM</h2>

<form action="/products?action=create" method="post">

    ID:<br>
    <input type="number" name="id"><br><br>

    Tên sản phẩm:<br>
    <input type="text" name="name"><br><br>

    Giá:<br>
    <input type="number" step="0.01" name="price"><br><br>

    Mô tả:<br>
    <input type="text" name="description"><br><br>

    Nhà sản xuất:<br>
    <input type="text" name="manufacturer"><br><br>

    <input type="submit" value="Thêm">

</form>

<br>

<a href="/products">Quay lại danh sách</a>

</body>
</html>