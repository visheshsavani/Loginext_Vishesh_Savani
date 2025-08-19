import model.Order;
import service.DeliveryService;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of customer orders (N): ");
        int N = sc.nextInt();

        System.out.print("Enter total number of drivers (M): ");
        int M = sc.nextInt();

        List<Order> orders = new ArrayList<>();

        
        for (int i = 1; i <= N; i++) {
            System.out.print("Enter order placement time and travel time for Customer " + i + ": ");
            int orderTime = sc.nextInt();
            int travelTime = sc.nextInt();
            orders.add(new Order(i, orderTime, travelTime));
        }

        
        DeliveryService service = new DeliveryService(M);

        System.out.println("\n--- Delivery Assignments ---");
        for (Order order : orders) {
            System.out.println(service.assignOrder(order));
        }

        int lastOrderTime = orders.get(N - 1).getOrderTime();
        service.printFinalDriverStatus(lastOrderTime);

        sc.close();
    }
}



