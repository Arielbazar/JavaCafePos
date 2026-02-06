package Jcafepos;
import java.util.*;
import java.sql.*;

public class Prodmenu extends Dbconnect {

    public void sMAnB() {
        Scanner input = new Scanner(System.in);

        try {
            connect();

            List<OrderItem> order = new ArrayList<>();
            boolean ordering = true;

            while (ordering) {
                System.out.println("========PRODUCTS CATEGORY MENU==============================================================");
                System.out.println("[1] Foods");
                System.out.println("[2] Drinks");
                System.out.println("[3] All");
                System.out.println("[0] Cancel");

                System.out.print("Choose Products category: ");
                int choice;
                try {
                    choice = Integer.parseInt(input.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a number.");
                    continue;
                }

                String category = null;
                if (choice == 0) break;
                else if (choice == 1) category = "Food";
                else if (choice == 2) category = "Drink";
                else if (choice == 3) category = null;
                else {
                    System.out.println("Invalid choice!");
                    continue;
                }

                // Fetch products from DB
                qry = "SELECT * FROM products" + (category != null ? " WHERE category = ?" : "");
                PreparedStatement pst = conn.prepareStatement(qry);
                if (category != null) pst.setString(1, category);
                ResultSet rs = pst.executeQuery();

                Map<Integer, Product> productMap = new HashMap<>();
                System.out.println("=============================OvO============================================================");
                System.out.println("ID  | Product                         | Price   | Stock");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String cat = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");

                    Product p = cat.equalsIgnoreCase("Drink") ?
                                new Drink(id, name, cat, price, stock) :
                                new Food(id, name, cat, price, stock);

                    productMap.put(id, p);
                    System.out.printf("%-3d | %-30s | ₱%8.2f | %5d%n", id, name, price, stock);
                }
                System.out.println("=============================OvO============================================================");

                if (productMap.isEmpty()) {
                    System.out.println("No products available in this category.");
                    continue;
                }

                // Select product
                System.out.print("Enter product ID to add to order (0 = done): ");
                int prodId = Integer.parseInt(input.nextLine());
                if (prodId == 0) {
                    ordering = false;
                    break;
                }
                if (!productMap.containsKey(prodId)) {
                    System.out.println("Invalid product ID!");
                    continue;
                }

                Product selected = productMap.get(prodId);

                System.out.print("Enter quantity: ");
                int qty = Integer.parseInt(input.nextLine());
                if (qty <= 0 || qty > selected.getStock()) {
                    System.out.println("Invalid quantity or not enough stock!");
                    continue;
                }

                // Add to order
                order.add(new OrderItem(selected, qty));
                System.out.println("Added to order: " + selected.getName() + " x " + qty);

               
                System.out.print("Add more products? (y/n): ");
                String more = input.nextLine().trim();
                if (!more.equalsIgnoreCase("y")) ordering = false;
            }

            
            if (!order.isEmpty()) {
             double grandTotal = 0;
              System.out.println("\n================= RECEIPT ================================================================");
              System.out.println("QTY | Product Name         | Price     | Subtotal");

    for (OrderItem item : order) {
        Product p = item.getProduct();
        int qty = item.getQty();
        double subtotal = item.getSubtotal();
        grandTotal += subtotal;

        
        System.out.printf("%-3d | %-20s | ₱%8.2f | ₱%8.2f%n",
                          qty, p.getName(), p.getPrice(), subtotal);


        qry = "UPDATE products SET stock=? WHERE id=?";
        pstmnt = conn.prepareStatement(qry);
        pstmnt.setInt(1, p.getStock() - qty);
        pstmnt.setInt(2, p.getid());
        pstmnt.executeUpdate();

        qry = "INSERT INTO sales (product_id, quantity, total) VALUES (?, ?, ?)";
        pstmnt = conn.prepareStatement(qry);
        pstmnt.setInt(1, p.getid());
        pstmnt.setInt(2, qty);
        pstmnt.setDouble(3, subtotal);
        pstmnt.executeUpdate();
    }
            System.out.println("");
            System.out.printf("GRAND TOTAL: ₱%.2f%n", grandTotal);
            System.out.println("");
            System.out.println("===== THANK YOU FOR YOUR PURCHASE! ==========================================================");}
            else {
               System.out.println("No products ordered.");
}

            conn.close();

        } catch (SQLException e) {
            System.out.println("Database error!");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unexpected error!");
            e.printStackTrace();
        }
    }
}
