public class Animal extends WithouthPrescription 
{
    
    public Animal(String code, String name, String description, int quantity, double unitPrice, boolean prescription, String category) 
    {
        super(code, name, description, quantity, unitPrice, prescription, category);
    }

    @Override
    public double calculateTaxRate(String location) 
    {
        return switch (location.toLowerCase()) 
        {
            case "continente", "madeira", "acores" -> 22; 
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