/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
public class Login {
    private String username;
    private String password;
    private String cellNumber;
    

    public Login(String username, String password, String cellNumber) {
    this.username = username;
    this.password = password;
    this.cellNumber = cellNumber;
}

    
    public boolean checkUserName(){
        return username.contains("_")&&username.length()<=5;
               
    }
    
    public boolean checkPasswordComplexity(){
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$");
        
    }
    
    public boolean checkCellNumber(){
        return cellNumber.matches("^\\+27\\d{9}$");
    }
    
    public String registerUser(){
        if (!checkUserName()){
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length. ";
                
        }
        
        if (!checkPasswordComplexity()){
            return "Password is not correctly formatted, please ensure thata the password contains atleast 8 charaters ,capital, number and aspecial charater";
           
        }
        
        if (!checkCellNumber()){
            return "Cellphone number is incorrectly formatted. It must start with the international code +27 followed by 9 digits.";
        }
        return "User registered successfully.";
    }
    
    public boolean loginUser(String inputUsername,String inputPassword){
        return this.username.equals(inputUsername)&& this.password.equals(inputPassword);
        
    }
    
    public String returnLoginStatus(String firstName, String lastName, String inputUsername, String inputPassword){
        if (loginUser(inputUsername,inputPassword)){
            return "Welcome "+ firstName + "," + lastName + " is great to see you again.";
        }else{
            return "Username or password incorrect, please try again.";
            
        }
    }

    
}
