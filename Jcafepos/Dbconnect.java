
package Jcafepos;
import java.sql.*;
import java.util.Scanner;
public class Dbconnect {
static String url,username,password,Surl,Suse,Spas,qry
,name,category,Srh,confi,again,
        Nname,Ncat,Npri,Nsto;
static int id,stock,Ntock,rws,prodId,idToDelete;
static double price,Total,Npric;
static char Peso ='₱';
PreparedStatement pstmnt;
Statement stmnt,Sstmnt,Dstmnt;
Connection conn;
ResultSet RS,SRS,DRS;
static boolean found = false,hasProducts;
    public  void Login2MDB(){
        Scanner in = new Scanner(System.in);
        System.out.println("==================LOGIN TO DATABASED========================================================");
        url = "jdbc:mariadb://localhost:3306/Jcafepos";
        System.out.print("Input your Username: ");
        username = in.nextLine().toLowerCase();
        System.out.print("Input your Password: ");
        password = in.nextLine().toLowerCase();
    }
    public void SaveURandPR(){
        Surl = url;
        Suse = username;
        Spas = password;
    }
  
    public  void connect(){
        try {
             SaveURandPR();
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection(url, Suse, Spas);
            if(Suse.equals("root") || Spas.equals("bazar12")){
                System.out.println("You are now Connected to the MariaDB(Database)!");
            }else{
                System.out.println("Invalid Username or Password!");
            }
        } catch (SQLException e) {
            System.out.println("DATABASE Connection error!");
        } catch (ClassNotFoundException e) {
            System.out.println("MariaDB JDBC not Found!");
           
    }
    }
}

