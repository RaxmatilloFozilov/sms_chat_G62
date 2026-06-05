package controller;

import static utils.Util.*;


public class AuthController {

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






    }

    public void  login(){


    }


}
