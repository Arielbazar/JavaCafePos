
package Jcafepos;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Dbconnect mdb = new Dbconnect();
        mdb.Login2MDB();
        mdb.connect();
        System.out.println("==============================================================================================");
        processMenu();
    }
    public static void processMenu(){
            System.out.println("====================PROCESS--OwO--MENU=======================================================");
            System.out.println("SELECTING.....");
            System.out.println("Select a process:\n"
                + "   [1] Menu (Buy Foods & Drinks)\n"
                + "   [2] Sales (History Sale)\n"
                + "   [3] Add Product\n"
                + "   [4] Edit Product\")\n"
                + "   [5] Delete Product\n"
                + "   [0] Exit");
        selectProcess();
    }
    public static void selectProcess(){
        try{
            Prodmenu First = new Prodmenu();
            SaleH Second = new SaleH();
            Scanner in = new Scanner(System.in);
            InsertProd ins = new InsertProd();
            productsUpdate pUp = new productsUpdate();
            DeleteProduct Dp = new DeleteProduct();
            System.out.print("Enter choice: "); int ch = in.nextInt();
            System.out.println("===================PROCESS---OvO---END======================================================");
            
            switch(ch){
                case 1:
                    First.sMAnB();
                    break;
                case 2:
                    Second.SalesHistory();
                    break;
                case 3:
                    ins.insertProduct();
                    break;
               
                case 4:
                   pUp.EDProduct();
                    break;
                case 5:
                    Dp.delProd();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("...Invalid choice!!!");
                    selectProcess();
                    break;
            }
            reRun();
        }  
        catch(Exception a){
            System.out.println("Input Mismatch");
            selectProcess();
            a.printStackTrace();
        }
        
    }public static  void reRun(){
        Scanner in = new Scanner(System.in);
        System.out.print("Do you want to Exit Program?[y/n]: ");
        String ans = in.nextLine();
        if(ans.equalsIgnoreCase("y")){
            System.out.println("Thank you...");
        } else if(ans.equalsIgnoreCase("n")){
            processMenu();
        } else{
            reRun();
        }
    }
}