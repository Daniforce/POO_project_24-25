import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Receipt implements Serializable
{
    private long number;
    private Client client;
    private String date;
    private List<Product> products;

    public Receipt() 
    {
        this.number = 0; 
        this.client = null; 
        this.date = "xx/xx/xxxx"; 
        this.products = new ArrayList<>();
    }

    public Receipt(long number, Client client, String date,List<Product> products) {
        this.number = number;
        this.client = client;
        this.date = date;
        this.products = new ArrayList<>();
    }


    public long getNumber() {
        return number;
    }
    public Client getClient() {
        return client;
    }
    public String getDate() {
        return date;
    }
    public List<Product> getProducts() {
        return products;
    }
    public void setNumber(long number) {
        this.number = number;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }


    public void addProduct(Product product) {
        products.add(product);
    }

    public double ValueWithoutTax() {
        double totalWithoutIVA = 0.0;

        for (Product product : products) {
            totalWithoutIVA += product.getUnitPrice() * product.getQuantity();
        }

        return totalWithoutIVA;
    }

    public double calculateTotalIVA() {
        double totalIVA = 0;
        for (Product product : this.products) {
            totalIVA += product.calculateIVA(client.getLocation()); 
        }
        return totalIVA;
    }
    
    public double calculateTotalWithIVA() {
        double totalWithIVA = 0.0;

        for (Product product : products) {
            double productValue = product.getUnitPrice() * product.getQuantity();
            double iva = product.calculateIVA(client.getLocation()); 
            totalWithIVA += productValue + iva;
        }

        return totalWithIVA;
    }

    @Override
    public String toString() 
    {
        String result = "\n-------------------------  Fatura #" + number + "  -------------------------\n";
        result += "\n------->   Cliente   <-------\n";
        result += "\n" + client + "\n\n";
        
        result += "---->  Lista de produtos  <----\n\n";
        
        for (Product product : products) 
        {
            double totalWithouthIVA = product.calculateTotalWithoutTax();
            double iva = product.calculateIVA(client.getLocation());
            double totalWithIVA = totalWithouthIVA + iva;

            result += product + "\n";

            result += "\n--> Total Sem IVA: " + String.format("%.2f", totalWithouthIVA) + "\n";
            result += "--> IVA: " + String.format("%.2f", iva) + "\n";
            result += "--> Total Com IVA: " + String.format("%.2f", totalWithIVA) + "\n\n\n";
        }

        result += "------>  Total  <------\n";

        result += "\nSem IVA: " + String.format("%.2f", ValueWithoutTax()) + "\n";
        result += "Do IVA: " + String.format("%.2f", calculateTotalIVA()) + "\n";
        result += "Com IVA: " + String.format("%.2f", calculateTotalWithIVA()) + "\n";

        return result;
    }
}