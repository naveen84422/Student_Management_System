<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>
	
	<div class="container">

		<div class="forms-container">
			<h1>Add Student page</h1>
		</div>
	
	<div class="forms-container">
		
		<form action="callingAddStudent">
			Name<input type="text" name="name" placeholder="name" required>
			email<input type="text" name="email" placeholder="email" required>
			course<input type="text" name="course" placeholder="course">
			fee<input type="number" name="fee" placeholder="fee">
			<button type="submit">Submit</button>
		</form>		
	</div>
	</div>
	
</body>
</html>