package test2;

import java.util.Scanner;

public class Test2 {

    
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        int select;
        
        System.out.println("---WELCOME TO MY ACTIVITY PORTFOLIO---");
        System.out.println("Name: BRENT HAYDEN FUENTES");
        System.out.println("Section: BSIT 2F");
        System.out.println("---------------------------------------");
        System.out.println("CONTENTS");
        System.out.println("---------------------------------------");
        System.out.println("1.Actvity No.1");
        System.out.print("Enter Selected Activity: ");
        select = sc.nextInt();
        
            if(select == 1){
                Activity1 ac1 = new Activity1();
                ac1.nameGreetings();
            }else{
                System.out.println("Activity Not Found");
            }
    }
    
}
