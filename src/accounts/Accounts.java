
package accounts;

import config.config;
import java.util.Scanner;

public class Accounts {
    
    public static void Viewaccount() {
        
        config conf = new config();
        String votersQuery = "SELECT * FROM Account_table";
        String[] votersHeaders = {"Id", "user", "pass", "em"};
        String[] votersColumns = {"Account_id", "Username", "Password", "Email"};
        
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
   
    public static void main(String[] args) {

        config conf = new config();
        
        Scanner in = new Scanner(System.in);
        
        System.out.println("[1] Add Account");
        System.out.println("[2] View Account");
        System.out.println("[3] Update Account");
        System.out.println("[4] Delete Account");
        System.out.println("Enter choice : ");
        int num = in.nextInt();
        
        
        
            if (num == 1){

                System.out.println("Enter Username : ");
                String username = in.next();

                System.out.println("Enter Password : ");
                String password = in.next();

                System.out.println("Enter Email Address : ");
                String email = in.next();

                String sql = "INSERT INTO Account_table ( Username, Password, Email) VALUES ( ?, ?, ?)";


                conf.addRecord(sql, username, password, email);

            }
            else if (num == 2 ){
                
                Viewaccount();

            }
            else if (num == 3 ){

                Viewaccount();

                System.out.println(" Enter the ACCOUNT id to update : ");
                int id = in.nextInt();

                System.out.println("Enter the NEW Username : ");
                String user = in.next();

                System.out.println("Enter the NEW Password : ");
                String pass = in.next();

                System.out.println("Enter the NEW Email Address : ");
                String em = in.next();



                String sql = "UPDATE Account_table SET Username = ?, Password = ?, Email = ?  WHERE Account_id = ?";

                conf.updateRecord(sql, user, pass, em, id);

            }
            else if (num == 4) {

                Viewaccount();
                 System.out.println(" Enter the ID want to DELETE : ");
                 int del = in.nextInt();



            //SQL Delete statement to delete a student by their ID
            String sql = "DELETE FROM Account_table WHERE Account_id = ?";

            conf.deleteRecord(sql, del);
            
            }

        
        
    }
    
}
