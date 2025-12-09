import java.util.Arrays;
import java.util.List;

public class ImageVerification {
    private String imageName;
    private String imageType;
    private String description;
    private User userId;

    
    public ImageVerification(String imageName, String imageType, String description, User userId) {
        this.imageName = imageName;
        this.imageType = imageType.toLowerCase();
        this.description = description;
        this.userId = userId;
    }


    public String getImageName() {
        return imageName;
    }

    public String getImageType() {
        return imageType;
    }

    public String getDescription() {
        return description;
    }

    public User getUserId() {
        return userId;
    }


    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setImageType(String imageType) {
        this.imageType = imageType.toLowerCase();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }


    public void uploadImage() {
        System.out.println("Uploading image: " + imageName + "." + imageType + " for User ID: " + userId.getUserID());
    }

    public boolean verifyImage() {
        if (imageType.equalsIgnoreCase("jpg")) {
            return true;
        } else if (imageType.equalsIgnoreCase("png")) {
            return true;
        } else if (imageType.equalsIgnoreCase("jpeg")) {
            return true;
        } else {
            return false;
        }
    }

    public String requestAIAnalysis(AIModel ai) {
       
        return ai.analyzeImageDescription(description);
        
    }

    public String getImageInfo() {
        return "User ID: " + userId.getUserID() + "\n" +
       "Image Name: " + imageName + "\n" +
       "Image Type: " + imageType + "\n" +
       "Description: " + description;

    }
}
