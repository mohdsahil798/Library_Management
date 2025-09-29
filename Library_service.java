package LibrarayProject;

import java.sql.*;
import java.time.LocalDate;

public class Library_service{

public void  addBook(String title, String author,int quantity) throws SQLException {
    String sql = "Insert into Books(title,author,quantity) values(?,?,?)";
    Connection conn = DbConnection.getConnection();
    PreparedStatement preparedStatement = conn.prepareStatement(sql);
    preparedStatement.setString(1,title);
    preparedStatement.setString(2, author);
    preparedStatement.setInt(3, quantity);
     preparedStatement.executeUpdate();
    System.out.println("Book added successfully!");

}

public void issueBook(int bookId, int memberId , String return_date) throws SQLException {
    String checkBook = "Select quantity From books WHERE book_id = ?";
    String issueSql = "INSERT INTO TRANSACTIONS (book_id,member_id,issue_date, return_date) VALUES (?,?,?,?)";
    String updateQty = "UPDATE books SET QUANTITY = QUANTITY - 1 WHERE book_id = ?";

    Connection conn = DbConnection.getConnection();
    PreparedStatement preparedStatement = conn.prepareStatement(checkBook);
    preparedStatement.setInt(1, bookId);
    ResultSet rs = preparedStatement.executeQuery();
    if (rs.next() && rs.getInt("quantity") > 0) {
        PreparedStatement preparedStatement1 = conn.prepareStatement(issueSql);
        PreparedStatement preparedStatement2 = conn.prepareStatement(updateQty);
        preparedStatement1.setInt(1, bookId);
        preparedStatement1.setInt(2, memberId);
        preparedStatement1.setDate(3, Date.valueOf(LocalDate.now()));
        preparedStatement1.setDate(4,Date.valueOf(return_date));
        preparedStatement1.executeUpdate();
        preparedStatement2.setInt(1,bookId);
        preparedStatement2.executeUpdate();
        System.out.println("Book issued successfully!");
    }else{
        System.out.println("Book not available!");
    }
}

public void returnBook(int transactionsId)throws  SQLException{
   String getBookId = "SELECT book_id FROM transactions WHERE transaction_id = ? AND returned = false";
   String updateTransaction = "UPDATE transactions SET returned = True, return_date = ? WHERE transaction_id = ?";
   String updateQty = "UPDATE BOOKS SET quantity = quantity + 1 WHERE book_id = ?";

   Connection conn = DbConnection.getConnection();
   PreparedStatement preparedStatement = conn.prepareStatement(getBookId);
   preparedStatement.setInt(1,transactionsId);
   ResultSet rs = preparedStatement.executeQuery();

   if(rs.next()){
       int book_Id = rs.getInt("book_id");
       PreparedStatement preparedStatement1 = conn.prepareStatement(updateTransaction);
       PreparedStatement preparedStatement2 = conn.prepareStatement(updateQty);
       preparedStatement1.setDate(1,Date.valueOf(LocalDate.now()));
       preparedStatement1.setInt(2,transactionsId);
       preparedStatement1.executeUpdate();

       preparedStatement2.setInt(1,book_Id);
       preparedStatement2.executeUpdate();
       System.out.println("Return Book Successfully!");
   }else {
       System.out.println("Invalid transactions or already returned!");
   }

}


public void showBooks()throws SQLException {
        String sql = "SELECT * FROM BOOKS";
        Connection conn = DbConnection.getConnection();
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        while (rs.next()) {
            System.out.println(rs.getInt("book_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("author") + " | Qty: " +
                    rs.getInt("quantity"));
        }
}
public void showIssuedBooks()throws SQLException{
    String sql = "SELECT t.transaction_id, b.title, m.name, t.issue_date, t.returned " + "From transactions t " +
            "Join Books b On t.book_id = b.book_id" + " Join members m On t.member_id = m.member_id" ;

    Connection conn = DbConnection.getConnection();
    Statement statement = conn.createStatement();
    ResultSet rs = statement.executeQuery(sql);
    while (rs.next()){
        System.out.println(rs.getInt("transaction_id") + " | " +
                rs.getString("title" ) + " | " +
                rs.getString("name") + " | " +
                rs.getDate("issue_date") + " | " +
                rs.getBoolean("returned"));
    }
}

public void addMembers(String name, String email) throws SQLException{
    String sql = "Insert into members(name,email) values(?,?)";
    Connection conn = DbConnection.getConnection();
    PreparedStatement preparedStatement = conn.prepareStatement(sql);
    preparedStatement.setString(1,name);
    preparedStatement.setString(2,email);
    preparedStatement.executeUpdate();
    System.out.println("Member register successfully!");
}
}
