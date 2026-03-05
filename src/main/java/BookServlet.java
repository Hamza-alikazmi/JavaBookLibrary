import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.Book;
import library.DBConnection;

import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/books") 
public class BookServlet extends HttpServlet {
    
    // 1. GET Method: Data dikhane aur Delete karne ke liye
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        // Delete logic
        if ("delete".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                deleteBook(id);
            } catch (Exception e) {
                e.printStackTrace();
            }
            response.sendRedirect("books"); 
            return;
        }
        //Edit Logic
        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Book existingBook = getBookById(id); // Method neechay hai
            request.setAttribute("book", existingBook);
            request.getRequestDispatcher("edit-book.jsp").forward(request, response);
            return;
        }
        
        // List logic
        List<Book> bookList = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM books";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price")
                );
                bookList.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("allBooks", bookList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("book-list.jsp");
        dispatcher.forward(request, response);
    }

    // 2. POST Method: Nayi book add karne ke liye
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String author = request.getParameter("author");
            double price = Double.parseDouble(request.getParameter("price"));

            updateBook(id, title, author, price);
            response.sendRedirect("books");
        } else {
        	  String title = request.getParameter("title");
              String author = request.getParameter("author");
              double price = Double.parseDouble(request.getParameter("price"));

              String sql = "INSERT INTO books (title, author, price) VALUES (?, ?, ?)";
              
              try (Connection conn = DBConnection.getConnection();
                   PreparedStatement pstmt = conn.prepareStatement(sql)) {
                  
                  pstmt.setString(1, title);
                  pstmt.setString(2, author);
                  pstmt.setDouble(3, price);
                  pstmt.executeUpdate();
                  
              } catch (SQLException e) {
                  e.printStackTrace();
              }
              response.sendRedirect("books");
          }
        }
    
        
      

    // 3. Helper Method: Delete Query chalane ke liye
    private void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // 1. Specific book nikalne ke liye
    private Book getBookById(int id) {
        Book book = null;
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM books WHERE id = ?");
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                book = new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getDouble("price"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return book;
    }

    // 2. Data update karne ke liye
    private void updateBook(int id, String title, String author, double price) {
        String sql = "UPDATE books SET title=?, author=?, price=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setDouble(3, price);
            pstmt.setInt(4, id);
            pstmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
} 