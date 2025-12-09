import java.util.*;
class DietPlan {
    private String dietPlanId;
    private String userID;
    private String dietPlanInput;
    private String generatedPlan;

    private AIModel aiModel;
    Scanner scanner=new Scanner(System.in);

    public DietPlan(String userID) {
        this.userID = userID;
        this.dietPlanId = "DP1";
        this.aiModel = new AIModel("Diet-AI");
    }

    public void setDietPlanInput(String input) {

        this.dietPlanInput = input;
        System.out.println("User diet input: " + dietPlanInput);
    }


    public String getUserID() {
        return userID;
    }

    public void analysis() {
    System.out.println("Analyzing diet using AI Model: " + aiModel.getModelName());
    this.generatedPlan = aiModel.generatePlan(dietPlanInput);  
    System.out.println("Analysis complete.");
}


    public void generatePlan() {
        if (generatedPlan == null) {
            System.out.println("Please run analysis first.");
        } else {
            System.out.println("Generated Diet Plan for UserID " + userID + ":\n" + generatedPlan);
        }
    }

    public void getFeedback(Scanner scanner) {
    System.out.print("Please provide your feedback on the diet plan: ");
    String feedback = scanner.nextLine();
    System.out.println("Feedback collected: " + feedback);
}

}
