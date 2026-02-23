package org.example;

public class UserRegistrationCustomException {
    String regexForMail="^[a-z]+(\\.[a-z]+)?@[a-z]+\\.[a-z]{2}(\\.[a-z]{2})?$";
    String regex="^[A-Z][a-z]{2,}$";
    String regexForNumber="^[0-9]{2}\\s[6-9][0-9]{9}$";
    String regexForPassword="^(?=.*[A-Z])(?=.*[0-9])(?=.*[~!@#$%^&?]).{8,}$";

    public void CheckValidFirstName(String firstname) throws UserRegistrationException{
        if(!firstname.matches(regex)){
            throw new UserRegistrationException("INVALID FIRST NAME");
        }
    }
    public void CheckLastName(String lastname) throws UserRegistrationException{
        if(!lastname.matches(regex)){
            throw new UserRegistrationException("INVALID LAST NAME");
        }
    }
    public void CheckMAil(String mail) throws UserRegistrationException{
        if(!mail.matches(regexForMail)){
            throw new UserRegistrationException("INVALID MAIL");
        }
    }
    public void CheckNumber(String number) throws UserRegistrationException{
        if(!number.matches(regexForNumber)){
            throw new UserRegistrationException("INVALID NUMBRE");
        }
    }
    public void CheckLPassword(String password) throws UserRegistrationException{
        if(!password.matches(regexForPassword)){
            throw new UserRegistrationException("INVALID LAST NAME");
        }
    }
    public static void main(String[] args) {
        UserRegistrationCustomException obj=new UserRegistrationCustomException();
        try {
            obj.CheckValidFirstName("Sujal");
            obj.CheckLastName("Sachdeva");
            obj.CheckMAil("sujal@gmail.co");
            obj.CheckNumber("91 7009327221");
            obj.CheckLPassword("Sachdeva0@");
            System.out.println("ALL INPUTS ARE VALID");
        } catch (UserRegistrationException e) {
            System.out.println(e.getMessage());
        }
    }
}
