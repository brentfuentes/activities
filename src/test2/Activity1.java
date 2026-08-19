package test2;

import java.util.Scanner;

public class Activity1 {
    
    public void nameGreetings(){
        
        Scanner sc = new Scanner(System.in);
        String name;
        int byear;
        System.out.print("Enter you name:");
        name = sc.nextLine();
        System.out.print("Enter your birthyear:");
        byear = sc.nextInt();
        
        System.out.println("Greetings: "+name+"\nYour age is:"+(2026-byear));
    }
}
