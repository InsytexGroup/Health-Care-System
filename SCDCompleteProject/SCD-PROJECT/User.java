import java.util.*;

class User {
    private String userName;
    private String email;
    private String ID;
    private String medicalHistory;
    private List<String> symptoms = new ArrayList<>();
    private String uploadedImage;
    Scanner scanner=new Scanner(System.in);
    public void placeOrder(Pharmacy pharmacy, int orderId, Medicine selectedMedicine) {
        System.out.println("User selected medicine: " + selectedMedicine.getMedicineName());
        pharmacy.placeOrder(orderId, ID, selectedMedicine);
    }

    public void inputSymptoms(String symptoms) {
        this.symptoms.addAll(Arrays.asList(symptoms));
    }

    public void getDietPlan(DietPlan dp) {
        dp.generatePlan();
        dp.getFeedback(scanner);
    }

    public void putEmail(String email) {
        this.email = email;
    }

    public void putName(String name) {
        this.userName = name;
    }

    public void putID(String id) {
        this.ID = id;
    }

    public void putMedicalHistory(String history) {
        this.medicalHistory = history;
    }

    public String getSymptoms() {
        return String.join(", ", symptoms);
    }

    public void inputImage(String image) {
        this.uploadedImage = image;
    }

    public String getUserID() {
        return this.ID;
    }

    public String getEmail() {
        return this.email;
    }
}