<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.productmanager.model.Product" %>

<html>
<head>
    <title>Danh sách sản phẩm</title>
</head>
<body>

<h2>DANH SÁCH SẢN PHẨM</h2>

<form action="/products" method="get">
    <input type="hidden" name="action" value="search">

    <input type="text"
           name="keyword"
           placeholder="Nhập tên sản phẩm">

    <input type="submit" value="Tìm kiếm">
</form>

<br>

<a href="/products?action=create">
    Thêm sản phẩm mới
</a>

<br><br>

<table border="1" cellpadding="8">

    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Giá</th>
        <th>Mô tả</th>
        <th>Nhà sản xuất</th>
        <th>Chức năng</th>
    </tr>

    <%
        List<Product> productList =
                (List<Product>) request.getAttribute("productList");

        if(productList != null){

            for(Product p : productList){
    %>

    <tr>

        <td><%=p.getId()%></td>

        <td><%=p.getName()%></td>

        <td><%=p.getPrice()%></td>

        <td><%=p.getDescription()%></td>

        <td><%=p.getManufacturer()%></td>

        <td>

            <a href="/products?action=view&id=<%=p.getId()%>">
                View
            </a>

            |

            <a href="/products?action=edit&id=<%=p.getId()%>">
                Edit
            </a>

            |

            <a href="/products?action=delete&id=<%=p.getId()%>"
               onclick="return confirm('Bạn có chắc muốn xóa?')">

                Delete

            </a>

        </td>

    </tr>

    <%
            }
        }
    %>

</table>

</body>
</html>