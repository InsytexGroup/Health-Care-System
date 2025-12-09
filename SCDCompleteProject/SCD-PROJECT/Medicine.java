class Medicine{

	private String medicineName;
	private int medicineId;
	private float price;
	private int quantity;

    public Medicine(String medicineName, int medicineId, float price, int quantity) {
        this.medicineName = medicineName;
        this.medicineId = medicineId;
        this.price = price;
        this.quantity = quantity;
    }

    public boolean checkAvailability() {
        if (quantity > 0) {
            return true;
        } else {
            System.out.println("Out of Stock");
            return false;
        }
    }


    public float getPrice() {
        return price;
    }
    public String getMedicineName() {
        return medicineName;
    }

    public int getMedicineId() {
        return medicineId;
    }

	
}