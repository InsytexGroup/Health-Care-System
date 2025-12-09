import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AIModel ai = new AIModel("AI HealthCare");

        // Login Phase
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your User ID: ");
        String userID = scanner.nextLine();

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        Authentication auth = Authentication.getInstance(userID, name, email);
        auth.login(userID);

        if (!auth.isLoggedIn()) {
            System.out.println("Access denied. Exiting system.");
            return;
        }

        // Main Menu after login
        while (true) {
            System.out.println("\n\n=========================");
            System.out.println(" Welcome to AI HealthCare ");
            System.out.println("=========================\n");
            System.out.println("Options: Diet Plan | Symptom Check | Image Verification | Place Order | Exit");
            System.out.print("What do you want me to generate today? ");
            String demand = scanner.nextLine().toLowerCase();
            System.out.println();

            if (demand.equalsIgnoreCase("diet plan")) {
                // No changes here
                System.out.print("Enter your name: ");
                name = scanner.nextLine();
                System.out.print("Enter your User ID: ");
                userID = scanner.nextLine();

                if (userID.isEmpty()) {
                    System.out.println("User ID cannot be empty. Diet plan generation aborted.");
                } else {
                    System.out.print("Would you like a personalized diet plan or choose from standard plans? (personalized/menu): ");
                    String choice = scanner.nextLine().toLowerCase();

                    DietPlan plan = new DietPlan(userID);

                    if (choice.equals("personalized")) {
                        System.out.print("Enter your health goal (e.g., low sugar, weight loss, vegetarian, balanced): ");
                        String goal = scanner.nextLine();

                        System.out.println("\n=============== Diet Plan : ============\n");
                        plan.setDietPlanInput(goal);
                        plan.analysis();
                        plan.generatePlan();
                        plan.getFeedback(scanner);
                        System.out.print("Enter your email to receive meal reminders: ");
                        email = scanner.nextLine();
                        ai.sendMealReminders(email);

                    } else if (choice.equals("menu")) {
                        System.out.println("\n~~~~~~~~~ Standard Diet Plan Menu:~~~~~~~~~");
                        System.out.println("1. Low Sugar Diet");
                        System.out.println("2. Weight Loss Plan");
                        System.out.println("3. High Protein Diet");
                        System.out.println("4. Vegetarian Plan");
                        System.out.println("5. Balanced Diet");

                        System.out.print("Enter the number of the plan you want to view: ");
                        String menuChoice = scanner.nextLine();

                        String mappedGoal = switch (menuChoice) {
                            case "1" -> "low sugar";
                            case "2" -> "weight loss";
                            case "3" -> "high protein";
                            case "4" -> "vegetarian";
                            case "5" -> "balanced";
                            default -> "";
                        };

                        System.out.println("\n ~~~~~~~~~Diet Plan Menu~~~~~~~~\n");
                        if (mappedGoal.isEmpty()) {
                            System.out.println(" Invalid selection.");
                        } else {
                            plan.setDietPlanInput(mappedGoal);
                            plan.analysis();
                            plan.generatePlan();
                            plan.getFeedback(scanner);
                            System.out.print("Enter your email to receive meal reminders: ");
                            email = scanner.nextLine();
                            ai.sendMealReminders(email);
                        }

                    } else {
                        System.out.println(" Invalid option. Please type 'personalized' or 'menu'.");
                    }
                }

            } else if (demand.equals("symptom check")) {
                System.out.print("Enter your name: ");
                name = scanner.nextLine();
                System.out.print("Enter your User ID: ");
                userID = scanner.nextLine();

                SymptomChecker checker = new SymptomChecker(userID, ai);

                while (true) {
                    System.out.print("Enter a symptom (or type 'done' to finish): ");
                    String symptom = scanner.nextLine();

                    if (symptom.equalsIgnoreCase("done")) break;

                    System.out.println();
                    checker.inputSymptom(symptom);
                }

                System.out.println("Symptom analysis completed.");
                checker.showPossibleDiagnosis();

            } else if (demand.equalsIgnoreCase("image verification")) {
                System.out.print("Enter your name: ");
                name = scanner.nextLine();
                System.out.print("Enter your User ID: ");
                String userId = scanner.nextLine();

                User tempUser = new User();
                tempUser.putName(name);
                tempUser.putID(userId);

                System.out.print("Enter image name (without extension): ");
                String imageName = scanner.nextLine();

                String imageType;
                boolean isValidFormat = false;

                do {
                    System.out.print("Enter image type (jpg/png/jpeg): ");
                    imageType = scanner.nextLine();

                    ImageVerification tempCheck = new ImageVerification(imageName, imageType, "", tempUser);
                    isValidFormat = tempCheck.verifyImage();

                    if (!isValidFormat) {
                        System.out.println(" No other format can be accepted by the system. Supported formats: jpg, png, jpeg.");

                        System.out.print("Do you want to enter the image type again? (yes/no): ");
                        String tryAgain = scanner.nextLine().toLowerCase();

                        if (!tryAgain.equals("yes")) {
                            System.out.println(" Image verification canceled.");
                            return;
                        }
                    }

                } while (!isValidFormat);

                System.out.print("Describe the image (e.g., fracture in arm, swelling, tumor, infection, bleeding): ");
                String description = scanner.nextLine();

                ImageVerification image = new ImageVerification(imageName, imageType, description, tempUser);
                image.uploadImage();

                String result = image.requestAIAnalysis(ai);
                System.out.println("Image Verification Result: " + result);

                System.out.println("\nImage Info:");
                System.out.println(image.getImageInfo());

            } else if (demand.equals("place order")) {
                User user = new User();
                Pharmacy pharmacy = new Pharmacy();

                System.out.print("Enter your name: ");
                user.putName(scanner.nextLine());

                System.out.print("Enter your email: ");
                user.putEmail(scanner.nextLine());

                System.out.print("Enter your ID: ");
                user.putID(scanner.nextLine());

                System.out.print("Enter your medical history: ");
                user.putMedicalHistory(scanner.nextLine());

                System.out.print("Enter your symptoms (comma-separated): ");
                user.inputSymptoms(scanner.nextLine());

                System.out.print("Upload image file name: ");
                user.inputImage(scanner.nextLine());

                System.out.println("\nWelcome, " + user.getUserID() + "!");
                pharmacy.showAvailableMedicines();

                Medicine selectedMed = null;
                int orderId = 1;

                while (true) {
                    System.out.print("\nEnter the medicine ID you want to order: ");
                    if (scanner.hasNextInt()) {
                        int medId = scanner.nextInt();
                        selectedMed = pharmacy.getMedicineId(medId);

                        if (selectedMed != null && selectedMed.checkAvailability()) {
                            user.placeOrder(pharmacy, orderId, selectedMed);
                            scanner.nextLine();
                            break;
                        } else {
                            System.out.println("Medicine not available or out of stock.");
                            selectedMed = null;
                            scanner.nextLine();
                            System.out.print("Do you want to try another medicine? (yes/no): ");
                            String choice = scanner.nextLine().toLowerCase();
                            if (!choice.equals("yes")) {
                                System.out.println("Returning to main menu...");
                                break;
                            }
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a valid medicine ID.");
                        scanner.nextLine();
                    }
                }

                if (selectedMed != null) {
                    System.out.print("\nDo you want to track or cancel your order? (track/cancel/none): ");
                    String action = scanner.nextLine().toLowerCase();

                    if (action.equals("track")) {
                        pharmacy.trackOrder(orderId);
                    } else if (action.equals("cancel")) {
                        pharmacy.cancelOrder(orderId);
                    } else {
                        System.out.println("No further action taken.");
                    }

                    System.out.println("\nUser Info:");
                    System.out.println("ID: " + user.getUserID());
                    System.out.println("Email: " + user.getEmail());
                    System.out.println("Symptoms: " + user.getSymptoms());
                }

            } else if (demand.equals("exit")) {
                auth.logout();
                System.out.print("Would you like to view your login history? (yes/no): ");
                String viewHistory = scanner.nextLine().toLowerCase();
                if (viewHistory.equals("yes")) {
                    auth.showLoginHistory();
                }
                System.out.println("Thank you for using AI HealthCare. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option! Please select a valid service.");
            }
        }

        scanner.close();
    }
}
