<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Simple Calculator</title>
</head>
<body>

<h1>Simple Calculator</h1>

<form action="calculate" method="post">

    First operand:
    <input type="number" step="any" name="first"><br><br>

    Operator:
    <select name="operator">
        <option value="+">Addition</option>
        <option value="-">Subtraction</option>
        <option value="*">Multiplication</option>
        <option value="/">Division</option>
    </select>

    <br><br>

    Second operand:
    <input type="number" step="any" name="second">

    <br><br>

    <input type="submit" value="Calculate">

</form>

</body>
</html>