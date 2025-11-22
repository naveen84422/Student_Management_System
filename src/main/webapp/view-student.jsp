<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>view student</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>

	<div class="container">

		<div class="forms-container">
			<h1>View Student page</h1>
		</div>

		<div class="forms-container">

			<form action="viewStudent" method="get">
				<input type="text" name="email" placeholder="Enter Email" required>
				<button type="submit">Search</button>
			</form>
		</div>
	</div>

</body>
</html>