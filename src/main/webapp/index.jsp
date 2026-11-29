<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Universal Converter</title>
</head>

<body>

<h1>Universal Converter</h1>

<form action="convert" method="post">

    <label for="converterType">
        Converter Type:
    </label>

    <select id="converterType"
            name="converterType">

        <option value="distance">
            Distance
        </option>

        <option value="weight">
            Weight
        </option>

        <option value="money">
            Money
        </option>

    </select>

    <br><br>

    <label for="value">
        Value:
    </label>

    <input type="number"
           step="any"
           id="value"
           name="value"
           required>

    <br><br>

    <label for="startType">
        Current Unit:
    </label>

    <input type="text"
           id="startType"
           name="startType"
           required>

    <br><br>

    <label for="newType">
        Convert To:
    </label>

    <input type="text"
           id="newType"
           name="newType"
           required>

    <br><br>

    <button type="submit">
        Convert
    </button>

</form>

</body>
</html>