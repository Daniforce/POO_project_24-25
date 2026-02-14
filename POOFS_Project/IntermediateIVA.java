public abstract class IntermediateIVA extends FoodProduct{
    private String category;

    public IntermediateIVA(String code, String name, String description, int quantity, double unitPrice,
                       boolean organic, String taxType, String category) {
        super(code, name, description, quantity, unitPrice, organic, taxType);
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
        return super.exportDetails() + "#" + category;
    }

    @Override
    public String toString() {
        return super.toString() + "--> Categoria: " + category  + '\n';
    }
}