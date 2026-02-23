package org.example;

import java.util.Scanner;

public class UserRegistrationProblemRegex {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first name");
        String firstname= sc.nextLine();
        System.out.println("Enter last name");
        String lastname= sc.nextLine();
        System.out.println("Enter valid email");
        String email= sc.nextLine();
        String regexForMail="^[a-z]+(\\.[a-z]+)?@[a-z]+\\.[a-z]{2}(\\.[a-z]{2})?$";
        String regex="^[A-Z][a-z]{2,}$";
        System.out.println("Enter valid mobile number");
        String number= sc.nextLine();
        String regexForNumber="^[0-9]{2}\\s[6-9][0-9]{9}$";

        System.out.println("Enter a valid password");
        String password= sc.nextLine();
        String regexForPassword="^(?=.*[A-Z])(?=.*[0-9])(?=.*[~!@#$%^&?]).{8,}$";
        if(password.matches(regexForPassword)){
            System.out.println("Valid password");
        }else {
            System.out.println("Not a valid password");
        }



        //validation for number
        if(number.matches(regexForNumber)){
            System.out.println("valid phone number");
        }else{
            System.out.println("Not valid phone number");
        }



        //validation for mail
        if(email.matches(regexForMail)){
            System.out.println("valid mail");
        }else{
            System.out.println("not a valid email");
        }

       // validation for first name
        if(firstname.matches(regex)){
            System.out.println("valid first name ");
        }else{
            System.out.println("Invalid first name");
        }
    }
}
