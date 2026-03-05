<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Book</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .container { width: 300px; border: 1px solid #ccc; padding: 20px; border-radius: 8px; }
        input { width: 100%; padding: 8px; margin: 10px 0; }
        .save-btn { background-color: #28a745; color: white; border: none; padding: 10px; width: 100%; cursor: pointer; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Add New Book</h2>
        <form action="books" method="post">
            <label>Title:</label>
            <input type="text" name="title" required>
            
            <label>Author:</label>
            <input type="text" name="author" required>
            
            <label>Price:</label>
            <input type="number" step="0.01" name="price" required>
            
            <button type="submit" class="save-btn">Save Book</button>
        </form>
        <br>
        <a href="books">Cancel</a>
    </div>
</body>
</html>