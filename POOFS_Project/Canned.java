public class Canned extends IntermediateIVA 
{

    public Canned(String code, String name, String description, int quantity, double unitPrice,
                    boolean organic, String taxType, String category) 
    {
        super(code, name, description, quantity, unitPrice, organic, taxType, category);
    }

    @Override
    public double calculateTaxRate(String location) {
        int baseRate = switch (location.toLowerCase()) {
            case "continente" -> 13;
            case "madeira" -> 12;
            case "acores" -> 9;
            default -> throw new IllegalArgumentException("Localização inválida.");
        };

        return baseRate;
    }

    @Override
    public  String exportDetails()
    {
        return super.exportDetails();
    }
    
    @Override
    public String toString() {
        return super.toString();
    }
}
