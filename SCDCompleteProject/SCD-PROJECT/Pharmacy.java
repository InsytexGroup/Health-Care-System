import java.util.*;
class Pharmacy {
    private String pharmacyName = "City Pharmacy";
    private Map<Integer, String> orderMap = new HashMap<>();
    private List<Medicine> inventory = new ArrayList<>();

    public Pharmacy() {
        inventory.add(new Medicine("Panadol", 101, 25.5f,100));
        inventory.add(new Medicine("Brufen", 102, 30.0f,200));
        inventory.add(new Medicine("Disprin", 103, 10.0f,300));
        inventory.add(new Medicine("Augmentin", 104, 120.0f, 50));       
        inventory.add(new Medicine("Zyrtec", 105, 35.0f, 150));           
        inventory.add(new Medicine("Losec", 106, 60.0f, 100));            
        inventory.add(new Medicine("Flagyl", 107, 40.0f, 80));            
        inventory.add(new Medicine("Calpol", 108, 28.0f, 100));          
        inventory.add(new Medicine("Strepsils", 109, 15.0f, 90));        
        inventory.add(new Medicine("Buscopan", 110, 50.0f, 70)); 
        }

    public void showAvailableMedicines() {
        System.out.println("Available Medicines:");
        for (Medicine med : inventory) {
            System.out.println(med.getMedicineId() + ": " + med.getMedicineName() + " - Rs. " + med.getPrice());
        }
    }

   
    public void placeOrder(int orderId, String userId, Medicine medicine) {
        orderMap.put(orderId, userId);
        System.out.println("Order " + orderId + " placed by user " + userId + " for medicine " + medicine.getMedicineName());
    }

    public void cancelOrder(int orderId) {
        if (orderMap.containsKey(orderId)) {
            System.out.println("Order " + orderId + " canceled.");
            orderMap.remove(orderId);
        } else {
            System.out.println("Order not found.");
        }
    }

    public void trackOrder(int orderId) {
        if (orderMap.containsKey(orderId)) {
            System.out.println("Order " + orderId + " is being processed.");
        } else {
            System.out.println("Order not found.");
        }
    }
    public Medicine getMedicineId(int id) {
    for (Medicine med : inventory) {
        if (med.getMedicineId() == id) {
            return med;
        }
    }
    return null;
}

}
