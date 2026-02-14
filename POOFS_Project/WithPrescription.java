public class WithPrescription extends PharmacyProduct
{
    private String medicName;

    public WithPrescription(String code, String name, String description, int quantity, double unitPrice, boolean prescription, String medicName) {
        super(code, name, description, quantity, unitPrice, prescription);
        this.medicName = medicName;
    }


    public String getMedicName() {
        return medicName;
    }
    public void setMedicName(String medicName) {
        this.medicName = medicName;
    }

    
    @Override
    public double calculateTaxRate(String location) {
        return switch (location.toLowerCase()) {
            case "continente" -> 6;
            case "madeira" -> 5;
            case "acores" -> 4;
            default -> throw new IllegalArgumentException("Localização inválida.");
        };
    }

    @Override
    public String exportDetails()
    {
        return super.exportDetails() + medicName;
    }

    
    @Override
    public String toString() {
        return super.toString() + "--> Médico: " + medicName;
    }
}