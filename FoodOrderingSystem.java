package HotelManagement.com.HotelDetails;

import java.util.Scanner;

public class FoodOrderingSystem {
    public static void main(String[] args) {
        System.out.println("|---------------------------------|");
        System.out.println("|------Welcome To Food Plaza------|");
        System.out.println("|---------------------------------|");
        System.out.println("\n***********************************\n");
        System.out.println("|Are You Admin OR Customer :      ");
        System.out.println("|Enter One For Admin & Two For Customer");

        Scanner sc=new Scanner(System.in);
        int key=sc.nextInt();
        switch (key){
            case 1:
        FoodPlazaAdmin p1=new FoodPlazaAdmin();
                System.out.print("|Enter Id         :");
                int AdminId=sc.nextInt();
                System.out.print("|Enter PassWord   :");
                int AdminPass=sc.nextInt();
                if (AdminPass>0 && AdminId>0)
        p1.CheckForAdmin(AdminId,AdminPass);
                else System.out.println("Error");
                break;
            case 2:
                FoodPlazaCustomer C1=new FoodPlazaCustomer();
                C1.CustomerOnly();
        }

    }
}
