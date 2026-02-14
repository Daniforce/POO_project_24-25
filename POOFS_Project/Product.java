import java.io.Serializable;

public abstract class Product implements Serializable
{
    private String code;
    private String name;
    private String description;
    private int quantity;
    private double unitPrice;

    public Product() 
    {
        this.code = "Desconhecido";
        this.name = "Desconhecido";
        this.description = "Desconhecido";
        this.quantity = 0;
        this.unitPrice = 0.0;
    }

    public Product(String code, String name, String description, int quantity, double unitPrice) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }


    public String getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getUnitPrice() {
        return unitPrice;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }


    public double calculateIVA(String location) 
    {
        double taxRate = calculateTaxRate(location) / 100.0;
        return calculateTotalWithoutTax() * taxRate;
    }
    
    public abstract double calculateTaxRate(String location);

    public abstract String exportDetails();

    public double calculateTotalWithoutTax() {
        return quantity * unitPrice;
    }

    public double calculateTotalWithTax(String location) {
        return calculateTotalWithoutTax() + calculateIVA(location);
    }

    @Override
    public String toString() {
        return "-------- #" + code + " --------\n" + "\n--> Nome: " + name + '\n' + "--> Descrição: " + description + '\n' +
                "--> Quantidade: " + quantity + '\n' + "--> Preço: " + unitPrice + '\n';
    }
}