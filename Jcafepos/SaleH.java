
package Jcafepos;
import java.sql.*;

public class SaleH extends Dbconnect {
    char PESO ='₱';

    public void SalesHistory() {
        double grandTotal = 0;
        boolean hasSales = false;

        try {
            connect();
            
             stmnt = conn.createStatement();

          
             qry = "SELECT s.id AS sale_id, p.name AS product_name, s.quantity, s.total " +
                           "FROM sales s " +
                           "JOIN products p ON s.product_id = p.id " +
                           "ORDER BY s.id";
            RS = stmnt.executeQuery(qry);

            System.out.println("\n=========================-HISTORY SALE-===================================================");

            while (RS.next()) {
                hasSales = true;
                int saleId = RS.getInt("sale_id");
                String productName = RS.getString("product_name");
                int quantity = RS.getInt("quantity");
                double total = RS.getDouble("total");

                grandTotal += total;

               System.out.printf("Sale: %-2d | Qty: %-3d | ProductName: %-27s | Total: %c%8.2f%n",
    saleId, quantity, productName, PESO, total);
            }
            System.out.println("");
            if (!hasSales) {
                System.out.println("No sales yet.");
            }

        System.out.printf("TOTAL Amount: %c%.2f%n", PESO, grandTotal);
            RS.close();
            stmnt.close();
            conn.close();
        System.out.println("=========================-HISTORY SALE-===================================================");
        } catch (SQLException e) {
            System.out.println("Database error while fetching sales.");
            e.printStackTrace();
        }
    }
}

