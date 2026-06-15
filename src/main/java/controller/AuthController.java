package controller;

import javax.mail.Transport;
import dto.LoginDTO;
import dto.UserDTO;
import enums.UserRole;
import service.AuthService;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.time.LocalTime;
import java.util.Optional;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

import static utils.Util.*;


public class AuthController {

private final AuthService authService = AuthService.getInstance();

    public void authMenu(){

        while (true){
            System.out.println("""
                    1. Login
                    2. Registration
                    0. Exit""");
            int menu= getNum("Chose one");
            switch (menu){
                case 1-> login();
                case 2-> registration();
                case 0-> {return;}
            }


        }

    }
    public void registration(){

        String fullName = getStr("Enter full name");
        String email = getStr("Enter full email"); // alibek@gmail.com
        String password = getStr("Enter full password");


        int randomNumber = new Random().nextInt(10000,100000);

        sendMessage(email,randomNumber);

        LocalTime localTime = LocalTime.now().plusMinutes(1);


        int number = getNum("Enter code");

        if(localTime.now().isBefore(localTime) && number==randomNumber){

            System.out.println("Ok");
            UserDTO dto = new UserDTO(fullName, email, password);
           boolean res= authService.registration(dto);
           if (res){
               System.out.println("Success");
           }
           else {
               System.out.println("Registration error");
           }
        }
        else {
            System.out.println("Error");
        }



    }

    public void  login(){

        String email = getStr("Enter full email"); // alibek@gmail.com
        String password = getStr("Enter full password");

        LoginDTO dto = new LoginDTO( email, password);

       Optional<UserRole> optional= authService.login(dto);
        if (optional.isEmpty()){
            System.out.println("wrong");
            return;
        }

        UserRole role = optional.get();
        if (role.equals(UserRole.ADMIN)){
//            adminMenu();
        }else {
//            userMenu();
        }



    }

    private void  sendMessage(String email, int num){
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "sandbox.smtp.mailtrap.io" );
        properties.put("mail.smtp.port" , "2525");
        properties.put("mail.smtp.starttls.enable" , "true");
        properties.put("mail.smtp.auth" , "true");

        String userName = "f8c688858f2883";
        String password = "465464";

        Session session = getSession(properties, userName, password);

        Message message = new MimeMessage(session);

        try {
            message.setSubject("This is subject");
            message.setContent("<h1.style=\"color:red;\">Body of mail here: "+num+"   </h1>","text/html");;

                    message.setFrom(new InternetAddress());
            message.setRecipient(Message.RecipientType.TO, new  InternetAddress(email));

        }catch (MessagingException e ){

        }
        CompletableFuture.runAsync( ()->{
           try {
               Transport.send(message);
           } catch (MessagingException e){

           }

        });

        System.out.println("Message sent successfully");

    }

    private static Session getSession(Properties properties, String username, String password){

        return Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return super.getPasswordAuthentication();
            }
        });

    }


}
