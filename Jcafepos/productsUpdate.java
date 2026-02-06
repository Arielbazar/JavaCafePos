package Jcafepos;
import java.util.*;
public class productsUpdate extends Dbconnect {
    public void EDProduct() {

    Scanner in = new Scanner(System.in);

    try {
        connect();
        System.out.println("=========================SELECT A PRODUCT TO UPDATE!========================================");
        System.out.println("ID | Name                           | Category | Price     | Stock");
        qry = "SELECT * FROM products";
        stmnt = conn.createStatement();
         RS = stmnt.executeQuery(qry);

        hasProducts = false;

        while (RS.next()) {
            hasProducts = true;
            System.out.printf("%-2d | %-30s | %-8s | ₱%,7.2f | %5d%n",
            RS.getInt("id"),
            RS.getString("name"),
            RS.getString("category"),
            RS.getDouble("price"),
            RS.getInt("stock"));
        }

        if (!hasProducts) {
            System.out.println("No products available to edit.");
            return;
        }

  
        System.out.print("\nEnter Product ID to edit (0 = Cancel): ");
         id = Integer.parseInt(in.nextLine());
        System.out.println("=========================================================================================");
        System.out.println("----------------------------------------OwO----------------------------------------------");
        if (id == 0) return;

     
        qry = "SELECT * FROM products WHERE id = ?";
         pstmnt = conn.prepareStatement(qry);
        pstmnt.setInt(1, id);
        RS = pstmnt.executeQuery();

        if (!RS.next()) {
            System.out.println("No product found with that ID!");
            return;
        }

        System.out.println("\nEditing Product: " + RS.getString("name"));

  
        System.out.print("New Name (" + RS.getString("name") + "): ");
        Nname = in.nextLine();
        if (Nname.trim().isEmpty()) Nname = RS.getString("name");

        System.out.print("New Category [Food/Drink] (" + RS.getString("category") + "): ");
        Ncat = in.nextLine();
        if (Ncat.trim().isEmpty()) Ncat = RS.getString("category");

        System.out.print("New Price (" + RS.getDouble("price") + "): ");
        Npri = in.nextLine();
        Npric = Npri.trim().isEmpty() ? RS.getDouble("price") : Double.parseDouble(Npri);
        System.out.print("New Stock (" + RS.getInt("stock") + "): ");
        Nsto = in.nextLine();
        Ntock = Nsto.trim().isEmpty() ? RS.getInt("stock") : Integer.parseInt(Nsto);
        
        qry = "UPDATE products SET name=?, category=?, price=?, stock=? WHERE id=?";
         pstmnt = conn.prepareStatement(qry);

        pstmnt.setString(1, Nname);
        pstmnt.setString(2, Ncat);
        pstmnt.setDouble(3, Npric);
        pstmnt.setInt(4, Ntock);
        pstmnt.setInt(5, id);

        rws = pstmnt.executeUpdate();

        if (rws > 0) {
            System.out.println("\nProduct updated successfully!");
        } else {
            System.out.println("\nUpdate failed. No product updated.");
        }
        System.out.println("----------------------------------------OwO----------------------------------------------");
        conn.close();

    } catch (Exception e) {
        System.out.println("Error editing product!");
        e.printStackTrace();
    }
}
}