s<%@ page import="java.util.List" %>
<%@ page import="library.Book" %> 
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
    <title>Book Library</title>
    <style>
        table { width: 50%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #f4f4f4; }
    </style>
</head>
<body>
    <h2>📚 My Book Collection</h2>
    
    <table>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Author</th>
            <th>Price</th>
            <th>Actions</th>
        </tr>

        <% 
       
            // Servlet se bheji gayi list ko "Cast" karna
            List<Book> list = (List<Book>) request.getAttribute("allBooks"); 

            if (list != null && !list.isEmpty()) {
                for (Book b : list) {
        %>
            <tr>
                <td><%= b.getId() %></td>
                <td><%= b.getTitle() %></td>
                <td><%= b.getAuthor() %></td>
                <td>$<%= b.getPrice() %></td>
				<td>
				    <a href="books?action=edit&id=<%= b.getId() %>">Edit</a> | 
				    <a href="books?action=delete&id=<%= b.getId() %>" onclick="return confirm('Are you sure?')">Delete</a>
				</td>
            </tr>
        <% 
                }
            } else { 
        %>
            <tr>
                <td colspan="5" style="text-align:center;">Baad may chkr lgana</td>
            </tr>
        <% 
            } 
        %>
    </table>

    <br>
   <a href="add-book.jsp" style="text-decoration: none;">
    <button style="padding: 10px; background: #007bff; color: white; border: none; border-radius: 5px; cursor: pointer;">
        + Add New Book
    </button>
</a>
</body>
</html>