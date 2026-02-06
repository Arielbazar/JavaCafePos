/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Jcafepos;
import java.util.*;
import java.sql.*;
public class DeleteProduct extends Dbconnect {
    public void delProd() {
        Scanner in = new Scanner(System.in);

        try {
            connect();

            System.out.print("\nEnter product name to delete: ");
            Srh = in.nextLine().trim();

            if (Srh.isEmpty()) {
                System.out.println("Product name cannot be empty!");
                return;
            }

           
            qry = "SELECT * FROM products WHERE name LIKE ?";
            pstmnt = conn.prepareStatement(qry);
            pstmnt.setString(1, "%" + Srh + "%");
            RS = pstmnt.executeQuery();

            List<Integer> matchedIDs = new ArrayList<>();
           System.out.println("\n======================= PRODUCTS FOUND =================================================");
           System.out.println("ID | Name                          | Category     | Price     | Stock");
           while (RS.next()) {
              matchedIDs.add(RS.getInt("id"));
    
             System.out.printf( "%-2d | %-30s | %11s | ₱%8.2f | %d%n",
                 RS.getInt("id"),
                 RS.getString("name"),
                 RS.getString("category"),
                 RS.getDouble("price"),
                 RS.getInt("stock")
    );
}
            if (matchedIDs.isEmpty()) {
                System.out.println("No product found with that name!");
                return;
            }

           
            System.out.print("\nEnter Product ID to DELETE (0 = Cancel): ");
            idToDelete = Integer.parseInt(in.nextLine());
            if (idToDelete == 0) {
                System.out.println("Delete cancelled.");
                return;
            }
            if (!matchedIDs.contains(idToDelete)) {
                System.out.println("Invalid ID selected!");
                return;
            }

            // Confirm deletion
            System.out.print("Are you sure you want to DELETE this product? (y/n): ");
            String confirm = in.nextLine();
            if (!confirm.equalsIgnoreCase("y")) {
                System.out.println("Delete cancelled.");
                return;
            }

            
            qry = "DELETE FROM sales WHERE product_id = ?";
            pstmnt = conn.prepareStatement(qry);
            pstmnt.setInt(1, idToDelete);
            pstmnt.executeUpdate();

            
            qry = "DELETE FROM products WHERE id=?";
            pstmnt = conn.prepareStatement(qry);
            pstmnt.setInt(1, idToDelete);

            int rows = pstmnt.executeUpdate();
            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Delete failed.");
            }
            System.out.println("\n================================OwO====================================================");

            conn.close();

        } catch (Exception e) {
            System.out.println("Error deleting product!");
            e.printStackTrace();
        }
    }
}
