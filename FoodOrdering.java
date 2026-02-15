package HotelManagement.com.HotelDetails;

import com.Banking_System.HotelMenu;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FoodOrdering extends FoodMenu{
//here we create propertiesfor FoodOrdering;
    private int FoodItemNo;
    private int FoodQuantity;
    private String Name;
    public double GSTNo=0.05;
//    public static HashMap<Integer,FoodMenu> HotelMenu = new HashMap<>();
//    FoodPlazaAdmin Food1= new FoodPlazaAdmin();



    public  void GetRiqurement(){
        FoodPlazaAdmin Food=new FoodPlazaAdmin();
        ShowMenu(Food.InsertIntoHash());
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Item No : ");
        int ItemNo=sc.nextInt();
        FoodPlazaAdmin Food1= new FoodPlazaAdmin();

        if(Food1.InsertIntoHash().get(ItemNo)!=null) {
            setFoodItemNo(ItemNo);
            System.out.print("Enter Quantity : ");
            int FoodQuant=sc.nextInt();
            if(FoodQuant>0){
            setFoodQuantity(FoodQuant);
            }
            else {
                System.out.println("Quantity Should not be zero !!!");
                GetRiqurement();
            }
            sc.nextLine();
            System.out.print("Enter Name of Customer :");
            String Name=sc.nextLine();
            if(Name!=null) {
                setName(Name);
            }
            else {
                System.out.println("Name Should Not be Null");
                GetRiqurement();
            }
        }
        else {
            System.out.println("Wrong Item No\n Enter Again");
            GetRiqurement();
        }
    }

    public  void  ShowBill(){
        FoodPlazaAdmin Food1= new FoodPlazaAdmin();
        System.out.println("\n\n=============Bill=============\n");
        Map<Integer,FoodMenu> Menus= Food1.InsertIntoHash();
        FoodMenu select= Menus.get(getFoodItemNo());
        System.out.println("----------Food Plaza----------");
        System.out.println("------------------------------");
        System.out.println("Customer Name   :"+getName());
        System.out.println("Item No         :"+getFoodItemNo());
        System.out.println("Item Name       :"+select.getFoodName());
        System.out.println("Item Price      :"+select.getFoodPrice());
        System.out.println("Item Quantity   :"+getFoodQuantity());
        double GrandTotal= select.getFoodPrice()*getFoodQuantity();
        System.out.println("GST 5%          :"+GrandTotal*GSTNo);
        System.out.println("Total           :"+GrandTotal+" + "+GrandTotal*GSTNo);
        System.out.println("Grand Total     :"+(GrandTotal+(GrandTotal*GSTNo)));

    }

    //creating method for showing the menu
    public void ShowMenu(Map<Integer, FoodMenu> Menu1){
        System.out.println("ID | Food Name       | Price");
        System.out.println("----------------------------");
        Menu1.entrySet()
                .stream()
                .sorted(HashMap.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.printf("%-2d | %-15s | %.1f%n",
                                entry.getKey(),
                                entry.getValue().getFoodName(),
                                entry.getValue().getFoodPrice()));
    }
//Getters and setters
    public int getFoodItemNo() {
        return FoodItemNo;
    }

    public void setFoodItemNo(int foodItemNo) {
        FoodItemNo = foodItemNo;
    }

    public int getFoodQuantity() {
        return FoodQuantity;
    }

    public void setFoodQuantity(int foodQuantity) {
        FoodQuantity = foodQuantity;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
}
