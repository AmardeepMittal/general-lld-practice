// ****** It's better to write code in your local code editor and paste it back here *********

import java.util.*;
import java.util.stream.Collectors;


public class Solution implements Q05RestaurantRatingInterface {
    private Helper05 helper;

    public Solution(){}

    public void init(Helper05 helper){
        this.helper=helper;
        // helper.println("restaurant rating module initialized");
    }

    public void orderFood(String orderId, String restaurantId, String foodItemId) {

    }

    /**
     * when you(customer) are rating an order e.g giving 4 stars to an orders
     * then it means you are assigning 4 stars to both the food item
     * in that restaurant as well as 4 stars to the overall restaurant rating.
     * - rating ranges from 1 to 5, 5 is best, 1 is worst
     */
    public void rateOrder(String orderId, int rating) {

    }

    /**
     * - Fetches a list of top 20 restaurants
     * - unrated restaurants will be at the bottom of list.
     * - restaurants are sorted in descending order on average ratings
     * of the food item and then based on restaurant id lexicographically
     * - ratings are rounded down to 1 decimal point,
     *  i.e. 4.05, 4.08, 4.11, 4.12, 4.14 all become 4.1,
     *    4.15, 4.19, 4.22, 4.24 all become 4.2
     * - e.g. 'food-item-1':  veg burger is rated 4.3 in restaurant-4
     * and 4.6 in restaurant-6 then we will return ['restaurant-6', 'restaurant-4']
     */
    public List<String> getTopRestaurantsByFood(String foodItemId) {
        return new ArrayList<String>();
    }

    /**
     * - Here we are talking about restaurant's overall rating and NOT food item's rating.
     */
    public List<String> getTopRatedRestaurants() {
        return new ArrayList<String>();
    }
}

// uncomment below code in case you are using your local ide like intellij, eclipse etc and
// comment it back again back when you are pasting completed solution in the online CodeZym editor.
// if you don't comment it back, you will get "java.lang.AssertionError: java.lang.LinkageError"
// This will help avoid unwanted compilation errors and get method autocomplete in your local code editor.

interface IRatingObserver{
    void updateRating(Order order);
}

class RestaurantRatingMgr implements IRatingObserver {
    Map<String, Rating> restaurantMap;
    public RestaurantRatingMgr(){
        restaurantMap = new HashMap<>();
    }

    public void addRating(String restaurantId, double rating){
        if(!restaurantMap.containsKey(restaurantId)) return;
        Rating restaurantRating = restaurantMap.get(restaurantId);
        restaurantRating.addRating(rating);
    }

    public Rating getRating(String restaurantId){
        if(!restaurantMap.containsKey(restaurantId)) return null;
        return restaurantMap.get(restaurantId);
    }

    public List<String> getTopRatedRestaurants(){
        return restaurantMap.keySet().stream()
                .sorted(Comparator.comparingDouble((String k) -> restaurantMap.get(k).getRating()).reversed().thenComparing(k -> k))
                .collect(Collectors.toList());
    }

    @Override
    public void updateRating(Order order) {
        restaurantMap.putIfAbsent(order.restaurantId, new Rating(0.0));

        Rating rating = order.getRating();
        Rating restaurantRating = restaurantMap.get(order.restaurantId);
        restaurantRating.addRating(rating.getRating());
    }
}

class RestaurantRatingByFoodMgr implements IRatingObserver{
    Map<String, Map<String, Rating>> ratingsByFoodMap;
    public RestaurantRatingByFoodMgr(){
        ratingsByFoodMap = new HashMap<>();
    }

    public void addRating(String foodId, String restaurantId, double rating){
        if(!ratingsByFoodMap.containsKey(foodId)) return;
        Map<String, Rating> restaurantMap = ratingsByFoodMap.get(foodId);

        if(!restaurantMap.containsKey(restaurantId)) return;
        Rating restaurantRating = restaurantMap.get(restaurantId);
        restaurantRating.addRating(rating);
    }

    public List<String> getRestaurantsByRatings(String foodId){
        if(!ratingsByFoodMap.containsKey(foodId)) return null;
        Map<String, Rating> restaurantMap = ratingsByFoodMap.get(foodId);

        return restaurantMap
                .keySet()
                .stream()
                .sorted(Comparator.comparingDouble((String k) -> restaurantMap.get(k).getRating()).reversed().thenComparing(k -> k))
                .collect(Collectors.toList());
    }

    @Override
    public void updateRating(Order order) {
        ratingsByFoodMap.putIfAbsent(order.foodId, new HashMap<>());
        Map<String, Rating> restaurantRatingMap = ratingsByFoodMap.get(order.foodId);
        restaurantRatingMap.putIfAbsent(order.restaurantId, new Rating(0.0));

        Rating rating = order.getRating();
        Rating restaurantRating = restaurantRatingMap.get(order.restaurantId);
        restaurantRating.addRating(rating.getRating());
    }
}

class OrderMgr{
    Map<String, Order> orderMap;
    List<IRatingObserver> observers;
    public OrderMgr(){
        orderMap = new HashMap<>();
        observers = new ArrayList<>();
    }

    public void addObservers(IRatingObserver observer){
        observers.add(observer);
    }

    public void addOrder(String orderId, String restaurantId, String foodId){
        if(orderMap.containsKey(orderId)) return;
        Order order = new Order(orderId, restaurantId, foodId);
        orderMap.put(orderId, order);
    }

    public void rateOrder(String orderId, int rating){
        if(!orderMap.containsKey(orderId)) return;
        Order order = orderMap.get(orderId);
        order.setRating(new Rating(rating));
    }

    public void notifyAll(Order order){
        for(IRatingObserver observer : observers){
            observer.updateRating(order);
        }
    }
}


class Order {
    public String orderId;
    public String restaurantId;
    public String foodId;
    public Rating rating;

    public Order(String o, String r, String f) {
        orderId = o;
        restaurantId = r;
        foodId = f;
    }
    public void setRating(Rating rating){
        this.rating = rating;
    }
    public Rating getRating(){
        return rating;
    }
}

class Rating{
    public double sum;
    public int count;
    public Rating(double rating){
        sum = rating;
        count = 1;
    }
    public double getRating(){
        double avg = sum/ count;
        return Math.round((avg * 10) / 10);
    }
    public void addRating(double rating){
        sum += rating;
        count++;
    }
}

 interface Q05RestaurantRatingInterface {
     void init(Helper05 helper);

     void orderFood(String orderId, String restaurantId, String foodItemId);

     void rateOrder(String orderId, int rating);

     List<String> getTopRestaurantsByFood(String foodItemId);

     List<String> getTopRatedRestaurants();
 }

 class Helper05 {
     void print(String s) {
         System.out.print(s);
     }

     void println(String s) {
         System.out.println(s);
     }
 }
