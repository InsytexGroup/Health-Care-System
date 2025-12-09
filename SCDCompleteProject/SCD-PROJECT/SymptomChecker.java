import java.util.*;

class SymptomChecker {
    private String userID;
    private Map<Integer, String> checkedSymptoms = new HashMap<>();
    private int symptomIdCounter = 1;
    private AIModel aiModel;

    public SymptomChecker(String userID, AIModel aiModel) {
        this.userID = userID;
        this.aiModel = aiModel;
    }

    public void inputSymptom(String symptomLine) {
    String[] symptoms = symptomLine.split(",");

    for (String s : symptoms) {
        String symptom = s.trim();
        checkedSymptoms.put(symptomIdCounter++, symptom);
        System.out.println(" Symptom recorded: " + symptom);
        String analysis = aiModel.analyzeSymptom(symptom);
        System.out.println(" Possible analysis: " + analysis);
    }
}

    

    public void showPossibleDiagnosis() {
        System.out.println("\n AI Possible Diagnosis Based on Your Symptoms:");
        List<String> diagnoses = aiModel.listOfDiagnosis();
        for (String d : diagnoses) {
            System.out.println("• " + d);
        }
    }

}
