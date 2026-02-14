public abstract class WithouthPrescription extends PharmacyProduct{
    private String category;

    public WithouthPrescription(String code, String name, String description, int quantity, double unitPrice, boolean prescription, String category) {
        super(code, name, description, quantity, unitPrice, prescription);
        this.category = category;
    }

    @Override
    public abstract double calculateTaxRate(String location);

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public  String exportDetails()
    {
        return super.exportDetails() + category;
    }

    @Override
    public String toString() {
        return super.toString() + "--> Categoria: " + category;
    }
}
