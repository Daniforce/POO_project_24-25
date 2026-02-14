import java.io.Serializable;

public class Client implements Serializable {
    private String name;
    private String nif;
    private String location; 

    public Client() 
    {
        this.name = "Desconhecido";
        this.nif = "xxxxxxxxx";
        this.location = "Desconhecido";
    }

    public Client(String name, String nif, String location) 
    {
        this.name = name;
        this.nif = nif;
        this.location = location;
    }

    
    public String getName() { return name; }
    public String getNif() { return nif; }
    public String getLocation() { return location; }
    public void setName(String name) { this.name = name; }
    public void setNif(String nif) { this.nif = nif; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return "Cliente: " + name + '\n' + "NIF: " + nif + '\n' + "Localização: " + location;
    }
}