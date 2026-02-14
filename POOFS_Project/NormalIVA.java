public class NormalIVA extends FoodProduct
{
    
    public NormalIVA(String code, String name, String description, int quantity, double unitPrice,
                       boolean organic, String taxType) {
        super(code, name, description, quantity, unitPrice, organic, taxType);
    }

    @Override
    public double calculateTaxRate(String location) 
    {
        return switch (location.toLowerCase()) 
        {
            case "continente" -> 23;
            case "madeira" -> 22;
            case "acores" -> 16;
            default -> throw new IllegalArgumentException("Localização inválida.");
        };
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