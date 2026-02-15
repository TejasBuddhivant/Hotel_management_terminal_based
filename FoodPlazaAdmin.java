package HotelManagement.com.HotelDetails;

import com.Banking_System.HotelMenu;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FoodPlazaAdmin extends FoodOrdering implements Runnable{
    @Override
    public void run(){
        try {
            for(int i=0;i<3;i++) {
                Thread.sleep(500);
                System.err.print("! ");
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static HashMap<Integer,FoodMenu> HotelMenu= new HashMap<>();//instance tha

    public void CheckForAdmin(int AdminId,int AdminPassWord){
        if(AdminId==123 && AdminPassWord==4321){
            Scanner sc= new Scanner(System.in);
            System.out.println("Enter 1 for Adding Items in Menu : ");
            System.out.println("Enter 2 for Deleting Record From Menu :");
            System.out.println("Enter 3 for Update Record From Menu :");

            int key= sc.nextInt();
            switch (key){
                case 1:InsertIntoHashMap();break;
                case 2:
                    System.out.println("Enter Item Number For Deletion");
            DeleteItem(sc.nextInt());       //Not Working
            break;
                case 3:
                Updatevalues();
                break;
                default:
                    System.out.println("Error");
            }
        }
        else {
            System.err.print("Access Denied ");
            FoodPlazaAdmin p1=new FoodPlazaAdmin();
            Thread j1=new Thread(p1);
            j1.start();
        }
    }
    //creating method for updating values in Menu
    public void Updatevalues(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the item number:");
        int itemNumber=sc.nextInt();
        System.out.println("Enter Price For updating");
        double NewPrice=sc.nextDouble();
        System.out.println("Enter Item Name ");
        sc.nextLine();
        String NewName=sc.nextLine();
        FoodMenu f1= new FoodMenu();
        f1.setFoodPrice(NewPrice);
        f1.setFoodName(NewName);
        HashMap<Integer,FoodMenu>NewHotelMenu= new HashMap<>(InsertIntoHash());
      System.out.println("Record Replaced Code:"+NewHotelMenu.replace(itemNumber,f1));
      ShowMenu(NewHotelMenu);
    }

//creating method for deleting the item from menu
public void DeleteItem(int id){
        HashMap<Integer,FoodMenu>NewHotelMenu= new HashMap<>(InsertIntoHash());
    if(NewHotelMenu.containsKey(id)) {
        NewHotelMenu.remove(id);
        System.out.println("Deleted Successfully");
    } else {
        System.out.println("Item not found!");
    }
    ShowMenu(NewHotelMenu);
}
//creating method insert the values into hashMap

    public void InsertIntoHashMap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("How many Item you want to add");
        int itemno=sc.nextInt();
        for(int i=1;i<=itemno;i++){
            FoodMenu f1= new FoodMenu();
        sc.nextLine();
            System.out.println("Enter Food name");
            f1.setFoodName(sc.nextLine());
            System.out.println("Enter Food Price");
            f1.setFoodPrice(sc.nextDouble());

            InsertIntoHash().put(6+i,f1);
        }
        System.out.println("Record stored successfully");
        ShowMenu(InsertIntoHash());
    }


//    public static void main(String[] args) {
//        FoodPlazaAdmin p1=new FoodPlazaAdmin();
//        p1.CheckForAdmin(123,4321);
//            Thread j1=new Thread(p1);
//            j1.start();
//    }



    //put at least 5 items;
    public Map<Integer,FoodMenu> InsertIntoHash(){

        FoodMenu FoodNo1= new FoodMenu();
        FoodNo1.setFoodPrice(149);
        FoodNo1.setFoodName("Pizza");
        HotelMenu.put(1,FoodNo1);
        FoodMenu FoodNo2= new FoodMenu();

        FoodNo2.setFoodPrice(100);
        FoodNo2.setFoodName("Burger");
        HotelMenu.put(2,FoodNo2);

        FoodMenu FoodNo3= new FoodMenu();
        FoodNo3.setFoodPrice(250);
        FoodNo3.setFoodName("Panir Kofta");
        HotelMenu.put(3,FoodNo3);

        FoodMenu FoodNo4= new FoodMenu();
        FoodNo4.setFoodPrice(550);
        FoodNo4.setFoodName("Maharaja Thali");
        HotelMenu.put(4,FoodNo4);

        FoodMenu FoodNo5= new FoodMenu();
        FoodNo5.setFoodPrice(300);
        FoodNo5.setFoodName("Veg Thali");
        HotelMenu.put(5,FoodNo5);

        FoodMenu FoodNo6= new FoodMenu();
        FoodNo6.setFoodPrice(400);
        FoodNo6.setFoodName("Non-Veg Thali");
        HotelMenu.put(6,FoodNo6);

      return HotelMenu;
    }
}
