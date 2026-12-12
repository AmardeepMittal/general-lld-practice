package org.practice;

// ****** It's better to write code in your local code editor and paste it back here *********


import java.util.*;
import java.util.stream.Collectors;


public class FoodOrderingSolution implements Q05RestaurantRatingInterface {
    private Helper05 helper;
    RestaurantRatingByFoodMgr ratingByFoodMgr;
    RestaurantRatingMgr restaurantRatingMgr;
    OrderMgr orderMgr;

    public FoodOrderingSolution(){}

    public void init(Helper05 helper){
        this.helper=helper;
        ratingByFoodMgr = new RestaurantRatingByFoodMgr(helper);
        restaurantRatingMgr = new RestaurantRatingMgr(helper);
        orderMgr = new OrderMgr(helper);
        orderMgr.addObservers(ratingByFoodMgr);
        orderMgr.addObservers(restaurantRatingMgr);
         helper.println("restaurant rating module initialized");
    }

    public void orderFood(String orderId, String restaurantId, String foodItemId) {
        orderMgr.addOrder(orderId, restaurantId, foodItemId);
    }

    /**
     * when you(customer) are rating an order e.g giving 4 stars to an orders
     * then it means you are assigning 4 stars to both the food item
     * in that restaurant as well as 4 stars to the overall restaurant rating.
     * - rating ranges from 1 to 5, 5 is best, 1 is worst
     */
    public void rateOrder(String orderId, int rating) {
        orderMgr.rateOrder(orderId, rating);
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

        return ratingByFoodMgr.getRestaurantsByRatings(foodItemId);
    }

    /**
     * - Here we are talking about restaurant's overall rating and NOT food item's rating.
     */
    public List<String> getTopRatedRestaurants()
    {
        return restaurantRatingMgr.getTopRatedRestaurants();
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
    Helper05 helper;
    public RestaurantRatingMgr(Helper05 helper05){
        restaurantMap = new HashMap<>();
        this.helper = helper05;
    }

    public List<String> getTopRatedRestaurants(){
        return restaurantMap.keySet().stream()
                .sorted(Comparator.comparingDouble((String k) -> restaurantMap.get(k).getRating()).reversed().thenComparing(k -> k))
                .limit(20)
                .collect(Collectors.toList());
    }

    @Override
    public void updateRating(Order order) {
        helper.println("Restaurant Rating: "+ order.foodId + " " + order.restaurantId + " ");

        restaurantMap.putIfAbsent(order.restaurantId, new Rating());
        Rating rating = order.getRating();
        Rating restaurantRating = restaurantMap.get(order.restaurantId);
        restaurantRating.addRating(rating);
    }
}

class RestaurantRatingByFoodMgr implements IRatingObserver{
    Map<String, Map<String, Rating>> ratingsByFoodMap;
    Helper05 helper;
    public RestaurantRatingByFoodMgr(Helper05 helper05){
        ratingsByFoodMap = new HashMap<>();
        helper = helper05;
    }

    public List<String> getRestaurantsByRatings(String foodId){
        if(!ratingsByFoodMap.containsKey(foodId)) return new ArrayList<>();
        Map<String, Rating> restaurantMap = ratingsByFoodMap.get(foodId);

        return restaurantMap
                .keySet()
                .stream()
                .sorted(Comparator.comparingDouble((String k) -> restaurantMap.get(k).getRating()).reversed().thenComparing(k -> k))
                .limit(20)
                .collect(Collectors.toList());
    }

    @Override
    public void updateRating(Order order) {
        helper.println("Rating by Food: "+ order.foodId + " " + order.restaurantId + " ");
        ratingsByFoodMap.putIfAbsent(order.foodId, new HashMap<>());
        Map<String, Rating> restaurantRatingMap = ratingsByFoodMap.get(order.foodId);
        restaurantRatingMap.putIfAbsent(order.restaurantId, new Rating());

        Rating rating = order.getRating();
        restaurantRatingMap.get(order.restaurantId).addRating(rating);
    }
}

class OrderMgr{
    Map<String, Order> orderMap;
    List<IRatingObserver> observers;
    Helper05 helper;
    public OrderMgr(Helper05 helper){
        orderMap = new HashMap<>();
        observers = new ArrayList<>();
        this.helper = helper;
    }

    public void addObservers(IRatingObserver observer){
        observers.add(observer);
    }

    public void addOrder(String orderId, String restaurantId, String foodId){
        if(orderMap.containsKey(orderId)) return;
        Order order = new Order(orderId, restaurantId, foodId);
        orderMap.put(orderId, order);
        // Ratings should be updated only when an order is rated.
    }

    public void rateOrder(String orderId, int rating){
        if(!orderMap.containsKey(orderId)) return;
        Order order = orderMap.get(orderId);
        order.setRating(new Rating(rating));
        notifyAll(order);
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

    public Rating(){
        sum = 0.0;
        count = 0;
    }
    public double getRating(){
        if(count<=0) return 0;
        double rating = (double)sum/count;
        rating = (double)((int)((rating+0.05)*10))/10.0;
        return rating;
    }
    public void addRating(double rating){
        sum += rating;
        count++;
    }

    public void addRating(Rating rating){
        if(rating == null || rating.count == 0) return;
        sum += rating.sum;
        count += rating.count;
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
