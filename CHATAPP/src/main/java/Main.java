/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;


/**
 *
 * @author RC_Student_lab
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Welcome to QuickChat Registration!");
        
        //step 1: Registration
        System.out.println("Enter User Name");
        String username = input.nextLine();
        
        System.out.println("Enter password");
        String password = input.nextLine();
        
        System.out.println("Enter phone Number with country code(example e,g., +27123456456): ");
        String cellNumber = input.nextLine();
        
        //CREATE LOGIN OBJECT
        Login user = new Login(username,password,cellNumber);
        
        //DISPLAY THE registration  status
        System.out.println(user.registerUser());
        
        
        //Step 2login 
        System.out.println("\nPlease log in to continue");
        
        System.out.println("Please eneter username : ");
        String loginUsername = input.nextLine();
        
        System.out.println("Please enter your password : ");
        String loginPassword = input.nextLine();
        
            System.out.println("Please entere first name : ");
            String firstName = input.nextLine();
            
            System.out.println("Pleasee entere last name :  ");
            String lastName = input.nextLine();
            
            //Display login  status
            
            String loginMessage = user.returnLoginStatus(firstName,lastName,loginUsername,loginPassword);
            
            System.out.println(loginMessage);
            input.close();
      
        
        
        
        
        
    }

    
}
