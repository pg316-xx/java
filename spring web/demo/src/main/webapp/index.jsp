<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Registration Form</title>
</head>

<body>

    <h2>User Registration</h2>

    <form action="register" method="post">

        <label>Name:</label>
        <input type="text" name="name" required>
        <br><br>

        <label>Email:</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Password:</label>
        <input type="password" name="password" required>
        <br><br>

        <label>Age:</label>
        <input type="number" name="age">
        <br><br>

        <label>Gender:</label>

        <input type="radio" name="gender" value="Male">
        Male

        <input type="radio" name="gender" value="Female">
        Female

        <br><br>

        <label>Course:</label>

        <select name="course">
            <option value="CSE">CSE</option>
            <option value="ECE">ECE</option>
            <option value="EEE">EEE</option>
            <option value="MECH">Mechanical</option>
        </select>

        <br><br>

        <button type="submit">Register</button>

    </form>

</body>
</html>