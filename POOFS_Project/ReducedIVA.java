import java.util.List;

public class ReducedIVA extends FoodProduct{
    private List<String> certifications;

    public ReducedIVA(String code, String name, String description, int quantity, double unitPrice,
    boolean organic, String taxType, List<String> certifications) {
        super(code, name, description, quantity, unitPrice, organic, taxType);
        this.certifications = certifications;
    }

    
    public List<String> getCertifications() {
        return certifications;
    }
    public void setCertifications(List<String> certifications) {
        this.certifications = certifications;
    }

    @Override
    public  String exportDetails()
    {
        return super.exportDetails() + "#" + certifications;
    }

    @Override
    public double calculateTaxRate(String location) {
        int baseRate = switch (location.toLowerCase()) {
            case "continente" -> 6;
            case "madeira" -> 5;
            case "acores" -> 4;
            default -> throw new IllegalArgumentException("Localização inválida.");
        };

        if (certifications.size() == 4) {
            baseRate -= 1; 
        }

        return baseRate;
    }

    @Override
    public String toString() {
        return super.toString() + "--> Certificações: " + certifications + '\n';
    }
}