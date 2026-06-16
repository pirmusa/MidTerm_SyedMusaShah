<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!--
Syed Musa Shah, SID: 200637189
Purpose: Employment application form using HTML client-side validation only.
No JavaScript is used.
-->

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employment Application</title>

<style>
    body {
        font-family: Arial, sans-serif;
        margin: 30px;
    }

    .container {
        width: 700px;
        border: 1px solid #333;
        padding: 20px;
    }

    h1 {
        text-align: center;
        background-color: black;
        color: white;
        padding: 10px;
    }

    .section-title {
        background-color: black;
        color: white;
        padding: 8px;
        width: 250px;
        margin-top: 20px;
    }

    label {
        display: inline-block;
        width: 180px;
        margin-top: 10px;
    }

    input[type="text"],
    input[type="email"],
    input[type="date"] {
        width: 250px;
        padding: 5px;
    }

    .submit-btn {
        margin-top: 20px;
        padding: 10px 25px;
        background-color: black;
        color: white;
        border: none;
        cursor: pointer;
    }
</style>
</head>

<body>

<div class="container">

    <h1>Employment Application</h1>

    <form action="submitApplication" method="post">

        <div class="section-title">Personal Information</div>

        <label>Full Name:</label>
        <input type="text"
               name="fullName"
               maxlength="50"
               pattern="[A-Za-z ]{1,50}"
               title="Full name must contain letters and spaces only, maximum 50 characters."
               required>
        <br>

        <label>Current Address:</label>
        <input type="text" name="currentAddress">
        <br>

        <label>Contact Number:</label>
        <input type="text"
               name="contactNumber"
               maxlength="10"
               pattern="[0-9]{10}"
               title="Contact number must contain exactly 10 digits."
               required>
        <br>

        <label>Email Address:</label>
        <input type="email"
               name="emailAddress"
               title="Enter a valid email address."
               required>
        <br>

        <label>Highest Education:</label>
        <input type="text" name="highestEducation">
        <br>

        <label>Gender:</label>
        <input type="radio" name="gender" value="Male"> Male
        <input type="radio" name="gender" value="Female"> Female
        <input type="radio" name="gender" value="Other"> Other
        <br>

        <div class="section-title">Employment Eligibility</div>

        <label>Date Available:</label>
        <input type="date"
               name="dateAvailable"
               title="Select date only."
               required>
        <br>

        <label>Desired Position:</label>
        <input type="text" name="desiredPosition">
        <br>

        <label>Desired Salary: $</label>
        <input type="text"
               name="desiredSalary"
               maxlength="9"
               pattern="[0-9]{1,6}\.[0-9]{2}"
               placeholder="999900.60"
               title="Salary must be decimal format with up to 6 digits before decimal and 2 digits after decimal, e.g., 999900.60."
               required>
        <br>

        <label>Authorized to work?</label>
        <input type="radio" name="authorizedToWork" value="Yes"> Yes
        <input type="radio" name="authorizedToWork" value="No"> No
        <br>

        <label>Relatives in company?</label>
        <input type="radio" name="relativeInCompany" value="Yes"> Yes
        <input type="radio" name="relativeInCompany" value="No"> No
        <br>

        <label>If yes, explain:</label>
        <input type="text" name="explanation">
        <br>

        <input type="submit" class="submit-btn" value="Submit Application">

    </form>

</div>

</body>
</html>