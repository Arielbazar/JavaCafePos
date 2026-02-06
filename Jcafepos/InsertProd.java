
package Jcafepos;
import java.util.Scanner;
public class InsertProd extends Dbconnect{
    public void insertProduct(){
        inputProduct();
        System.out.println("====================SUCCESS ADDING A PRODUCT================================================");
        try{
            connect();
            String qry = "INSERT INTO products (name, category, price, stock) VALUES (?,?,?,?)";
        pstmnt = conn.prepareStatement(qry);
        pstmnt.setString(1, name);
        pstmnt.setString(2, category);
        pstmnt.setDouble(3,(price));
        pstmnt.setInt(4,(stock)); 

        int rowsInserted = pstmnt.executeUpdate();
        if (rowsInserted > 0) {
            System.out.println("Product inserted successfully!");
        }

    } catch (Exception e) {
        System.out.println("Insert Record Fail!!!!");
        e.printStackTrace();
    }
    }
    
    public void inputProduct(){
        Scanner input = new Scanner(System.in);
        System.out.println("====================ADD A NEW PRODUCT=======================================================");
        System.out.println("Enter Product: ");
        System.out.println("ID: " + id);
        System.out.print("Product Name: ");
        name = input.nextLine();
         while (true) {
            System.out.print("What Category [Food/Drink]: \n");
            category = input.nextLine().trim();

            if (category.equalsIgnoreCase("Food") || category.equalsIgnoreCase("Drink")) {
                break;
            } else {
                System.out.println("Invalid category! Please enter 'Food' or 'Drink'.");
            }
        }
        System.out.print("Input a price for the Product: " + Peso);
        price = input.nextDouble();
        System.out.print("Stock of the Product: ");
        stock = input.nextInt();

 
    }
    
    
}
