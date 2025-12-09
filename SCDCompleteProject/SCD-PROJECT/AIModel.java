import java.util.*;
public class AIModel {
    private String modelName;

    public AIModel(String modelName) {
        this.modelName = modelName;
    
    }
    public String getModelName(){
        return modelName;
    
    }

    public String generatePlan(String userInput) {
    userInput = userInput.toLowerCase();

    if (userInput.contains("low sugar")) {
        return "Breakfast: Oatmeal with Chia Seeds + Boiled Egg\n"
             + "Lunch: Grilled Chicken + Quinoa Salad\n"
             + "Dinner: Steamed Broccoli + Lentil Soup";

    } else if (userInput.contains("weight loss")) {
        return "Breakfast: Greek Yogurt + Berries\n"
             + "Lunch: Grilled Fish + Steamed Veggies\n"
             + "Dinner: Vegetable Soup + Mixed Greens";

    } else if (userInput.contains("high protein")) {
        return "Breakfast: Scrambled Eggs + Toast\n"
             + "Lunch: Beef Steak + Brown Rice\n"
             + "Dinner: Grilled Tofu + Chickpea Salad";

    } else if (userInput.contains("vegetarian")) {
        return "Breakfast: Banana Smoothie + Multigrain Toast\n"
             + "Lunch: Paneer Wrap + Vegetable Stir Fry\n"
             + "Dinner: Lentils + Brown Rice + Sauteed Spinach";

    } else if (userInput.contains("balanced")) {
        return "Breakfast: Eggs + Toast + Orange Juice\n"
             + "Lunch: Chicken Biryani + Cucumber Raita\n"
             + "Dinner: Pasta with Veggies + Yogurt";

    } else {
        return "Breakfast: Whole Wheat Bread + Boiled Egg\n"
             + "Lunch: Mixed Vegetable Curry + Chapati\n"
             + "Dinner: Rice + Daal + Salad";
    }
}


   public String analyzeSymptom(String symptom) {
        symptom = symptom.toLowerCase();

        switch (symptom) {
            case "fever":
                return "May be Flu, Infection or COVID-19.";
            case "cough":
                return "May be Cold, Allergy, or Throat Infection.";
            case "headache":
                return "May be Migraine, Tension or Dehydration.";
            case "stomach pain":
                return "May be Gastric issue or Food Poisoning.";
            case "body pain":
                return "May be Fatigue or Muscle Strain.";
            case "sneezing":
                return "May be Cold or Allergy.";
            case "shortness of breath":
                return "May be Asthma or Respiratory Infection.";
            case "diarrhea":
                return "May be Food Poisoning or Stomach Virus.";
            default:
                return "Unknown symptom, please consult a doctor.";
        }
    }

   public String analyzeImageDescription(String description) {
    String desc = description.toLowerCase();

    if (desc.contains("fracture")) {
        return "Fracture detected in X-ray.";
    } else if (desc.contains("tumor")) {
        return "Possible tumor found. Further investigation needed.";
    } else if (desc.contains("normal")) {
        return "Image appears normal.";
    } else if (desc.contains("swelling")) {
        return "Swelling detected in the scanned area.";
    } else if (desc.contains("infection")) {
        return "Signs of infection are visible.";
    } else if (desc.contains("bleeding")) {
        return "Internal bleeding suspected.";
    } else if (desc.contains("blockage")) {
        return "Possible arterial blockage found.";
    } else if (desc.contains("inflammation")) {
        return "Inflammation detected in the image.";
    } else {
        return "Unable to verify image. Further inspection needed.";
    }
}


    public void storeHistory(String userID, String diagnosis) {

        System.out.println("History stored for user: " + userID);
        System.out.println("Diagnosis: " + diagnosis);
    }


    public List<String> listOfDiagnosis() {
        List<String> diagnosis = new ArrayList<>();
        diagnosis.add("Flu / Viral Infection");
        diagnosis.add("Migraine");
        diagnosis.add("Dehydration");
        diagnosis.add("Fracture (from image verification)");
        diagnosis.add("Normal Condition");
        diagnosis.add("Unknown Condition");
        return diagnosis;
    }
    public void sendMealReminders(String userEmail) {
    System.out.println("Reminder to " + userEmail + ": Time for breakfast!");
    System.out.println("Reminder to " + userEmail + ": Time for lunch!");
    System.out.println("Reminder to " + userEmail + ": Time for dinner! ");
}

}
