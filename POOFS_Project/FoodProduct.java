public abstract class FoodProduct extends Product 
{
    private boolean organic;
    private String taxType; 

    public FoodProduct(String code, String name, String description, int quantity, double unitPrice,
                       boolean organic, String taxType) {
        super(code, name, description, quantity, unitPrice);
        this.organic = organic;
        this.taxType = taxType;
    }

    @Override
    public abstract double calculateTaxRate(String location);

    @Override
    public final double calculateIVA(String location) 
    {
        double taxRate = calculateTaxRate(location) / 100.0;
        double iva = getUnitPrice() * getQuantity() * taxRate;

        if (organic) 
        {
            iva -= iva * 0.1;
        }

        return iva;
    }

    @Override
    public  String exportDetails()
    {
        return String.valueOf(organic) + "#" + taxType;
    }

    public boolean getOrganic() {
        return organic;
    }
    public void setOrganic(boolean organic) {
        this.organic = organic;
    }
    public String getTaxType() {
        return taxType;
    }
    public void setTaxType(String taxType) {
        this.taxType = taxType;
    }

    @Override
    public String toString() {
        return super.toString() + "---> Biológico: " + organic + '\n' + "---> Tipo de taxa: " + taxType + '\n';
    }
}