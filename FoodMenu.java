package HotelManagement.com.HotelDetails;

public class FoodMenu {
    private double FoodPrice;
    private String FoodName;

//    Here we created Constructors
    public FoodMenu(){

    }
    public FoodMenu(String foodName, double foodPrice) {
        FoodName = foodName;
        FoodPrice = foodPrice;
    }

    //    Here we created Pojo classes
    public String getFoodName() {
        return FoodName;
    }

    public void setFoodName(String foodName) {
        FoodName = foodName;
    }

    public double getFoodPrice() {
        return FoodPrice;
    }

    public void setFoodPrice(double foodPrice) {
        FoodPrice = foodPrice;
    }

    @Override
    public String toString() {
        return "{" +
                 FoodName
                +" | "+ FoodPrice +
                '}';
    }
}
