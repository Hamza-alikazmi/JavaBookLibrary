<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="library.Book" %>
<html>
<body>
    <h2>Edit Book</h2>
    <% Book book = (Book) request.getAttribute("book"); %>
    
    <form action="books" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= book.getId() %>">

        Title: <input type="text" name="title" value="<%= book.getTitle() %>"><br>
        Author: <input type="text" name="author" value="<%= book.getAuthor() %>"><br>
        Price: <input type="number" step="0.01" name="price" value="<%= book.getPrice() %>"><br>
        
        <button type="submit">Update Book</button>
    </form>
</body>
</html>