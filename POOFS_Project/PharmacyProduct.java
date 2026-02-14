public abstract class PharmacyProduct extends Product 
{
    private  boolean prescription;

    public PharmacyProduct(String code, String name, String description, int quantity, double unitPrice,
                           boolean prescription) 
    {
        super(code, name, description, quantity, unitPrice);
        this.prescription = prescription;
    }


    public boolean getPrescricao() {
        return prescription;
    }
    public void setPrescricao(boolean prescricao) {
        this.prescription = prescricao;
    }

    @Override
    public abstract double calculateTaxRate(String location);
    
    @Override
    public String exportDetails()
    {
        return String.valueOf(prescription) + "#";
    }

    @Override
    public double calculateIVA(String location) {
        double taxRate = calculateTaxRate(location) / 100.0;
        return getUnitPrice() * getQuantity() * taxRate;
    }

    
    @Override
    public String toString() {
        return super.toString() + "-----> Prescrição médica: " + prescription + '\n';
    }
}
