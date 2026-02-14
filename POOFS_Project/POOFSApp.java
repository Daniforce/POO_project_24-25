import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class POOFSApp 
{
    private final Scanner scanner;
    private final InputHandler inputHandler;
    private ArrayList<Client> clients;
    private ArrayList<Receipt> receipts;
    
    private final String TXT_FILE = "Clients_receipts.txt";

    public POOFSApp() 
    {
        this.scanner = new Scanner(System.in); 
        this.clients = new ArrayList<>(); 
        this.receipts = new ArrayList<>(); 
        this.inputHandler = new InputHandler(scanner);
    }

    public POOFSApp(Scanner scanner) 
    {
        this.scanner = scanner;
        this.clients = new ArrayList<>();
        this.receipts = new ArrayList<>();
        this.inputHandler = new InputHandler(scanner);
    }

    public ArrayList<Client> getClients() 
    {
        return new ArrayList<>(clients); 
    }
    public ArrayList<Receipt> getReceipts() 
    {
        return new ArrayList<>(receipts);
    }
    public void setClients(ArrayList<Client> clients) 
    {
        this.clients = new ArrayList<>(clients); 
    }
    public void setReceipts(ArrayList<Receipt> receipts) 
    {
        this.receipts = new ArrayList<>(receipts); 
    }



    public static void main(String[] args) 
    {
        try (Scanner scanner = new Scanner(System.in)) 
        {
            POOFSApp app = new POOFSApp(scanner);
            boolean program = true;

            app.loadDataFromArquive();
            
            while (program)
            {
                System.out.println();
                app.showMenu();
                int opcao = app.inputHandler.ValidIntegerInput("Escolha uma opção: ",0,8);
                
                switch (opcao) 
                {
                    case 1 -> 
                    {
                        System.out.println("\nDigite o número.");
                        System.out.println("1 - Criar Cliente");
                        System.out.println("2 - Editar Cliente");

                        int choice = app.inputHandler.ValidIntegerInput("Introduza: ",1,2);
                        
                        switch (choice) 
                        {
                            case 1 -> app.createCliente();
                            case 2 -> app.editClient();
                            default -> 
                            {
                                System.out.println("\nOpção inválida.");
                            }
                        }
                    }
                    case 2 -> app.listClients();
                    case 3 -> 
                    {
                        System.out.println("\nDigite o número.");
                        System.out.println("1 - Criar Fatura");
                        System.out.println("2 - Editar Fatura");

                        int choice = app.inputHandler.ValidIntegerInput("Introduza: ",1,2);
                        
                        switch (choice) 
                        {
                            case 1 -> app.createReceipt();
                            case 2 -> app.editReceipt();
                            default -> 
                            {
                                
                                System.out.println("\nOpção inválida.");
                            }
                        }
                    }
                    case 4 -> app.listReceipts();
                    case 5 -> app.seeReceipt();
                    case 6 ->
                    {
                        System.out.print("\nDigite o nome do ficheiro a importar: ");
                        String fileName = app.inputHandler.inputName();
                        app.loadTextData(fileName);
                    }
                    case 7 -> 
                    {
                        System.out.print("\nDigite o nome do ficheiro a exportar: ");
                        String fileName = app.inputHandler.inputName();
                        app.saveTextData(fileName);
                    }
                    case 8 -> System.out.println(app);
                    case 0 -> 
                    {
                        app.saveDataToArchive();
                        program = false;
                    }
                    default -> 
                    {
                        System.out.println("\nOpção inválida. Tente novamente.\n");
                    }
                }
            }
            System.out.println("\nA sair...\n");
        }
    }

    private void showMenu() 
    {
        System.out.println("\n--------------------- Bem-vindo ao POOFS App ------------------");
        System.out.println("\nMenu:");
        System.out.println("1. Criar e editar cliente");
        System.out.println("2. Listar clientes");
        System.out.println("3. Criar e editar fatura");
        System.out.println("4. Listar Faturas");
        System.out.println("5. Visualizar fatura");
        System.out.println("6. Importar faturas");
        System.out.println("7. Exportar faturas");
        System.out.println("8. Mostrar estatísticas");
        System.out.println("0. Sair");
        System.out.println("\n------------------------------ // -----------------------------\n");
    }




    private void editClient()
    {
        listClients();
        System.out.println("\nTerá que introduzir o NIF do cliente a ser editado.");
        String clientNif = inputHandler.inputNif();
        
        Client client = searchClientByNIF(clientNif); 
        if (client == null) 
        {
            System.out.println("\nCliente não encontrado.");
            return;
        }

        boolean editing = true;

        while (editing) 
        {
            System.out.println();
            System.out.println(client);
            System.out.println("\nDigite o número do que quer editar.");
            System.out.println("1 - Nome");
            System.out.println("2 - NIF");
            System.out.println("3 - Localização");
            System.out.println("4 - Sair");

            int option = inputHandler.ValidIntegerInput("Escolha uma opção: ", 1, 4);

            switch (option) 
            {
                case 1 -> 
                {
                    System.out.print("Digite o novo nome: ");
                    String newName = inputHandler.inputName();
                    client.setName(newName);
                    System.out.println("\nNome atualizado com sucesso!");
                }
                case 2 -> 
                {
                    boolean validNif = false;

                    while (!validNif) 
                    {
                        System.out.print("Introduza o novo NIF. ");
                        String newNif = inputHandler.inputNif();

                        try 
                        {
                            verifyExistClient(newNif);
                            client.setNif(newNif);
                            System.out.println("\nNIF atualizado com sucesso!");
                            validNif = true;
                        } catch (IllegalArgumentException e) 
                        {
                            System.out.println("\nJá existe!");
                        }
                    }
                }
                case 3 -> 
                {
                    System.out.print("Digite a nova localização: ");
                    String newLocation = inputHandler.inputLocation();
                    client.setLocation(newLocation);
                    System.out.println("\nLocalização atualizada com sucesso!");
                }
                case 4 -> 
                {
                    System.out.println("\nCliente atualizado com sucesso!");
                    editing = false;
                }
                default -> 
                {
                    System.out.println("\nOpção inválida.");
                }
            }
        }
    }

    private void editReceipt()
    {
        listReceipts();
        System.out.println("\nTerá que introduzir o número da fatura a ser editada.");
        System.out.print("Introduza: ");
        long receiptNumber = inputHandler.inputInt();

        Receipt receipt = searchReceiptByNumber(receiptNumber);
        if (receipt == null) 
        {
            System.out.println("\nFatura não encontrada.");
            return;
        }

        boolean editing = true;

        while (editing) 
        {
            System.out.println("\nDigite o número do que quer editar.");
            System.out.println("1 - Cliente");
            System.out.println("2 - Data");
            System.out.println("3 - Número");
            System.out.println("4 - Produtos");
            System.out.println("5 - Sair");

            int option = inputHandler.ValidIntegerInput("Escolha uma opção: ", 1, 5);

            switch (option) 
            {
                case 1 -> 
                {
                    System.out.print("Acerca do NIF do novo cliente.\n");
                    String newClientNif = inputHandler.inputNif();
                    Client newClient = searchClientByNIF(newClientNif);
                    if (newClient == null) 
                    {
                        System.out.println("\nCliente não encontrado.");
                    } else 
                    {
                        receipt.setClient(newClient); 
                        System.out.println("\nCliente atualizado com sucesso!");
                    }
                }
                case 2 ->
                {
                    System.out.print("Acerca da nova data. ");
                    String newDate = inputHandler.inputDate();
                    receipt.setDate(newDate);
                    System.out.println("\nData atualizada com sucesso!");
                }
                case 3 -> 
                {
                    System.out.print("Introduza o novo número da fatura: ");
                    while (true) 
                    {
                        try 
                        {
                            int newReceiptNumber = inputHandler.inputInt();
                            if (newReceiptNumber <= 0) 
                            {
                                System.out.println("\nO número da fatura deve ser um inteiro positivo. Tente novamente.\n");
                                continue;
                            }
                            
                            boolean exists = false;
                            for (Receipt allReceipt : receipts) 
                            {
                                if (allReceipt.getNumber() == newReceiptNumber) 
                                {
                                    exists = true;
                                    break;
                                }
                            }
                            if (exists) 
                            {
                                System.out.print("\nEsse número já está atribuído a outra fatura. \nEscolha um número diferente:");
                            } 
                            else 
                            {
                                receipt.setNumber(newReceiptNumber);
                                System.out.println("\nNúmero da fatura atualizado com sucesso!\n");
                                break;
                            }
                        } 
                        catch (NumberFormatException e) 
                        {
                            System.out.println("\nEntrada inválida. Insira um número inteiro válido.\n");
                        }
                    }
                }
                case 4 -> 
                {
                    editProducts(receipt); 
                }
                case 5 -> 
                {
                    System.out.println("\nFatura atualizada com sucesso!");
                    editing = false;
                }
                default -> 
                {
                    System.out.println("\nOpção inválida.");
                }
            }
        }
    }
    
    private void editProducts(Receipt receipt) 
    {
        List<Product> products = receipt.getProducts();
        boolean edit = true;
    
        while (edit) 
        {
            System.out.println("\nLista de produtos da fatura:\n");

            int total = products.size();

            for (int i = 0; i < total; i++) 
            {
                System.out.println("Produto " + (i + 1) + " - " + products.get(i).getName());
                System.out.println();
            }
            System.out.println(" 1 - Adicionar um produto");
            System.out.println(" 2 - Editar um produto (dados gerais)");
            System.out.println(" 3 - Remover um produto");
            System.out.println(" 4 - Sair\n");
    
            int option = inputHandler.ValidIntegerInput("Escolha o número: ", 1, 4);
    
            switch (option) 
            {
                case 1 -> 
                {
                    System.out.println("\nAdicionando novo produto...\n");
                    createProduct(receipt);
                }
                case 2->
                {
                    System.out.println(receipt.getProducts());
                    int productToEdit = inputHandler.ValidIntegerInput("Digite o número do produto que deseja editar: ", 1, receipt.getProducts().size());
                    
                    editProductDetails(products.get(productToEdit - 1));
                }
                case 3 -> 
                {
                    if (products.isEmpty()) 
                    {
                        System.out.println("\nNão há produtos para remover.\n");
                    } 
                    else 
                    {
                        int productToRemove = inputHandler.ValidIntegerInput("Digite o número do produto que deseja remover: ", 1, receipt.getProducts().size());
                        
                        products.remove(productToRemove - 1);

                        System.out.println("\nProduto removido com sucesso!\n");
                    }
                }
                case 4 -> 
                {
                    System.out.println("\nEdição de produtos concluída.\n");
                    edit = false;
                }
                default -> 
                {
                    System.out.println("\nOpção inválida...\n");
                }
            }
        }
    }

    private void editProductDetails(Product product) 
    {
        boolean editing = true;
    
        while (editing) 
        {
            System.out.println("\nProduto selecionado:");
            System.out.println(product);
            System.out.println("\nDigite o número do que quer editar:");
            System.out.println("1 - Nome");
            System.out.println("2 - Preço");
            System.out.println("3 - Quantidade");
            System.out.println("4 - Descrição");
            System.out.println("5 - Sair");
    
            int option = inputHandler.ValidIntegerInput("Escolha uma opção: ", 1, 5);
    
            switch (option) 
            {
                case 1 -> 
                {
                    System.out.print("\nDigite o novo nome: ");
                    String newName = inputHandler.inputName();
                    product.setName(newName);
                    System.out.println("\nNome atualizado com sucesso!");
                }
                case 2 -> 
                {
                    System.out.print("\nDigite o novo preço: ");
                    double newPrice = inputHandler.inputDouble();
                    product.setUnitPrice(newPrice);
                    System.out.println("\nPreço atualizado com sucesso!");
                }
                case 3 -> 
                {
                    System.out.print("\nDigite a nova quantidade: ");
                    int newQuantity = inputHandler.inputInt();
                    product.setQuantity(newQuantity);
                    System.out.println("\nQuantidade atualizada com sucesso!");
                }
                case 4 -> 
                {
                    System.out.print("\nDigite a nova descrição: ");
                    String newDescription = scanner.nextLine();
                    product.setDescription(newDescription);
                    System.out.println("\nDescrição atualizada com sucesso!");
                }
                case 5 -> 
                {
                    editing = false;
                    System.out.println("\nProduto atualizado com sucesso!\n");
                }
                
                default -> 
                {
                    System.out.println("\nOpção inválida.\n");
                }
            }
        }
    }

    private void createCliente() 
    {
        System.out.println("\n----------- Adicionar Cliente -----------\n");

        System.out.print("\nDigite o nome do cliente: ");
        String name = inputHandler.inputName();

        String nif = inputHandler.inputNif();

        try 
        {
            verifyExistClient(nif);
            String location = inputHandler.inputLocation();
            Client client = new Client(name, nif, location);
            clients.add(client);
            System.out.println("\nCliente adicionado com sucesso...");
        } catch (IllegalArgumentException e) 
        {
            System.out.println(e.getMessage());
        }
        System.out.println("---------------------//------------------");
    }

    private void createReceipt() 
    {
        System.out.println("\n----------- Adicionar Fatura -----------\n");

        long numberReceipt = receipts.size() + 1;

        String clientNif = inputHandler.inputNif();
    
        Client client = searchClientByNIF(clientNif);
        if (client == null) {
            System.out.println("Erro: Cliente com NIF " + clientNif + " não encontrado.");
            return;
        }
    
        String date = inputHandler.inputDate();
    
        Receipt receipt = new Receipt(numberReceipt, client, date, new ArrayList<>());
    
        System.out.println("\nAdicione os produtos à fatura:");
        while (true) 
        {
            createProduct(receipt);

            System.out.print("\nDeseja adicionar outro produto? " + '\n');
            System.out.println("--> True");
            System.out.println("--> False");
            System.out.print("Introduza: ");
            if (!inputHandler.inputBoolean()) 
            {
                break;
            }
        }
    
        receipts.add(receipt);

        System.out.println("\nFatura adicionada com sucesso...");
        System.out.println("-----------------------------------------");
    }

    private void createProduct(Receipt receipt)
    {
        String code = String.valueOf(receipt.getProducts().size() + 1);

        System.out.print("\nNome do Produto: ");
        String productName = inputHandler.inputName();

        System.out.print("Digite a descrição do produto: ");
        String description = scanner.nextLine();

        System.out.print("Quantidade: ");
        int quantity = inputHandler.inputInt();

        System.out.print("Preço Unitário: ");
        double price = inputHandler.inputDouble();
        
        String type = inputHandler.inputTypeProduct();

        switch (type) 
        {
            case "A" -> 
            {
                System.out.print("\nO produto é biológico? "+ '\n');
                System.out.println("--> True");
                System.out.println("--> False");
                System.out.print("Introduza: ");
                boolean organic = inputHandler.inputBoolean();

                String taxType = inputHandler.inputTaxType();

                FoodProduct foodProduct;
                switch (taxType.toLowerCase()) 
                {
                    case "reduzida" -> 
                    {
                        List<String> certifications = inputHandler.inputCertifications();
                        foodProduct = new ReducedIVA(code, productName, description, quantity, price, organic, taxType,  certifications);
                    }
                    case "intermedia" -> 
                    {
                        System.out.println("\nCategorias:");
                        System.out.println("--> Congelados");
                        System.out.println("--> Enlatados");
                        System.out.println("--> Vinhos");

                        String categoriaEscolhida = inputHandler.inputFoodCategory();
                        foodProduct = switch (categoriaEscolhida) 
                        {
                            case "congelados" -> new Frozen(code, productName, description, quantity, price, organic, taxType, categoriaEscolhida);
                            case "enlatados" -> new Wines(code, productName, description, quantity, price, organic, taxType, categoriaEscolhida);
                            case "vinhos" -> new Canned(code, productName, description, quantity, price, organic, taxType, categoriaEscolhida);
                            default -> throw new IllegalArgumentException("Categoria intermedia inválida.");
                        };
                    }
                    case "normal" -> 
                    {
                        foodProduct = new NormalIVA(code, productName, description, quantity, price, organic, taxType);
                    }
                    default -> throw new IllegalArgumentException("Tipo de taxa inválida.");
                }
                receipt.addProduct(foodProduct);
            }
    
            case "F" -> 
            {
                System.out.print("\nO produto exige prescrição? " + '\n');
                System.out.println("--> True");
                System.out.println("--> False");
                System.out.print("Introduza: ");
                boolean prescrition = inputHandler.inputBoolean();

                if (prescrition) 
                {
                    System.out.print("\nDigite o nome do médico: ");
                    String MedicName = inputHandler.inputName();
                    WithPrescription withPrescription = new WithPrescription(code, productName, description, quantity, price, prescrition, MedicName);
                    receipt.addProduct(withPrescription);
                } else 
                {
                    System.out.println("\nCategorias:");
                    System.out.println("--> Animais");
                    System.out.println("--> Bebe");
                    System.out.println("--> Bem estar");
                    System.out.println("--> Beleza");
                    System.out.println("--> Outro");

                    String category = inputHandler.inputPharmacyCategory();

                    WithouthPrescription withouthPrescription = switch (category) 
                    {
                        case "animais" -> new Animal(code, productName, description, quantity, price, prescrition, category);
                        case "bebes" -> new Baby(code, productName, description, quantity, price, prescrition, category);
                        case "bem estar" -> new WellBeing(code, productName, description, quantity, price, prescrition, category);
                        case "beleza" -> new Beauty(code, productName, description, quantity, price, prescrition, category);
                        case "outro" -> new Other(code, productName, description, quantity, price, prescrition, category);
                        default -> throw new IllegalArgumentException("Categoria inválida.");
                    };
                    receipt.addProduct(withouthPrescription);
                }
            }
    
            default -> System.out.println("Tipo de produto inválido. Escolha 'A' para Alimentar ou 'F' para Farmácia.");
        }
    }

    private void listClients() 
    {
        System.out.println("\n----------------------------- Lista de Clientes -----------------------------\n");
        System.out.printf("%-30s %-30s %-30s%n", "Nome", "NIF", "Localização");
        System.out.println("-----------------------------------------------------------------------------\n");

        if (clients.isEmpty()) 
        {
            System.out.println("Nenhum cliente cadastrado.");
        } 
        else 
        {
            for (Client client : clients) 
            {
                System.out.printf("%-30s %-30s %-30s\n", 
                    client.getName(), 
                    client.getNif(), 
                    client.getLocation());
            }
        }
        System.out.println("\n------------------------------------ // -------------------------------------");
    }

    private void listReceipts() 
    {
        System.out.println("\n-------------------------------------------------------- Lista de Faturas --------------------------------------------------------\n");
        System.out.printf("%-25s  %-25s  %-25s  %-25s  %-25s  %-25s%n",
                         "Número", "Cliente", "Localização", "N.º de Prod.", "Valor Total S/ IVA", "Valor Total C/ IVA");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------\n");
        if (receipts.isEmpty()) 
        {
            System.out.println("Nenhuma fatura cadastrada.");
        } 
        else 
        {
            for (Receipt receipt : receipts) 
            {
                System.out.printf("%-25d %-25s %-25s %-25d %-25.2f %-25.2f%n",
                                    receipt.getNumber(),
                                    receipt.getClient().getName(),
                                    receipt.getClient().getLocation(),
                                    receipt.getProducts().size(),
                                    receipt.ValueWithoutTax(),
                                    receipt.calculateTotalWithIVA());
            }
        }
        System.out.println("\n-------------------------------------------------------------- // ----------------------------------------------------------------");
    }

    private void seeReceipt() 
    {
        System.out.print("\nDigite o número da fatura: ");
        int number = inputHandler.inputInt();
    
        Receipt receipt = searchReceiptByNumber(number);
        if (receipt == null) 
        {
            System.out.println("\nFatura não encontrada.");
            return;
        }
    
        System.out.println(receipt);
    }

    private void loadTextData(String fileName) 
    {
        File file = new File(fileName);
        if (!file.exists()) 
        {
            System.out.println("\nFicheiro desconhecido com esse nome.\n");
            return; 
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
        {
            String line;
            boolean readingClients = true;
            Receipt currentReceipt = null;
    
            while ((line = reader.readLine()) != null) 
            {
                if (readingClients && line.trim().isEmpty()) 
                {
                    readingClients = false;
                    continue;
                }
                if (readingClients) 
                {
                    String[] parts = line.split("#");
                    if (parts.length == 3) 
                    {
                        String name = parts[0];
                        String clientNIF = parts[1];
                        String date = parts[2];

                        Client client = new Client(name, clientNIF, date);
                        clients.add(client);
                    }
                } 
                else 
                {
                    if (line.equals("---")) 
                    {
                        currentReceipt = null;
                        continue;
                    }
    
                    String[] parts = line.split("#");
        
                    if (parts.length == 3 && currentReceipt == null) 
                    {
                        long number = Long.parseLong(parts[0]);
                        String clientNIF = parts[1];
                        String date = parts[2];
        
                        Client client = searchClientByNIF(clientNIF);
                        if (client != null) 
                        {
                            Receipt existingReceipt = searchReceiptByNumber(number);
                            if (existingReceipt != null) 
                            {
                                long maxNumber = number;
                                for (Receipt receipt : receipts) 
                                {
                                    if (receipt.getNumber() > maxNumber) 
                                    {
                                        maxNumber = receipt.getNumber();
                                    }
                                }
                                number = maxNumber + 1;
                            }
                            currentReceipt = new Receipt(number, client, date, new ArrayList<>());
                            receipts.add(currentReceipt);
                        } else 
                        {
                            System.out.println("Cliente com NIF " + clientNIF + " não encontrado.");
                        }
                    } 
                    else if (parts.length >= 8 && currentReceipt != null) 
                    {
                        String productType = parts[0];
                        String productId = parts[1];
                        String productName = parts[2];
                        String productDescription = parts[3];
                        int quantity = Integer.parseInt(parts[4]);
                        double price = Double.parseDouble(parts[5]);
                        boolean booleanVariable = Boolean.parseBoolean(parts[6]);
                        String typeOrMedic = parts[7];
                            
                        String extraType = null;
                        List<String> certifications = null;
    
                        if (parts.length > 8) 
                        {
                            if (parts[8].contains("ISO22000") || parts[8].contains("FSSC22000") 
                                || parts[8].contains("HACCP") || parts[8].contains("GMP")) 
                            {
                                certifications = List.of(parts[8].split(","));
                            } 
                            else 
                            {
                                extraType = parts[8];
                            }
                        } 
    
                        Product product;
    
                        switch (productType) 
                        {
                            case "NormalIVA" -> 
                                product = new NormalIVA(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic);
                            case "ReducedIVA" -> 
                                product = new ReducedIVA(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic, certifications);
                            case "Frozen" -> 
                                product = new Frozen(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic, extraType);
                            case "Wines" -> 
                                product = new Wines(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic, extraType);
                            case "Canned" -> 
                                product = new Canned(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic, extraType);
                            case "WithPrescription" -> 
                                product = new WithPrescription(productId, productName, productDescription, quantity, price, booleanVariable, typeOrMedic);
                            case "Other" -> 
                                product = new Other(productId, productName, productDescription, quantity, price, booleanVariable, typeOrMedic);
                            case "Animal" -> 
                                product = new Animal(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic);
                            case "Beauty" -> 
                                product = new Beauty(productId, productName, productDescription, quantity, price, booleanVariable, typeOrMedic);
                            case "WellBeing" -> 
                                product = new WellBeing(productId, productName, productDescription, quantity, price, booleanVariable, typeOrMedic);
                            case "Baby" -> 
                                product = new Baby(productId, productName, productDescription, quantity, price, booleanVariable,  typeOrMedic);
                            default ->
                            {
                                System.out.println("Tipo de produto desconhecido: " + productType);
                                continue;
                            }
                        }
    
                        currentReceipt.addProduct(product);
                    }
                }
            }
            reader.close();
            System.out.println("\nFicheiro descarregado!");
        } catch (IOException e) 
        {
            System.out.println("Erro ao ler o arquivo de texto: " + e.getMessage());
        }
    }

    private void saveTextData(String fileName) 
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) 
        {
            for (Client client : clients) {
                String clientLine = client.getName() + "#" + client.getNif() + "#" + client.getLocation();
                writer.write(clientLine);
                writer.newLine();
            }
    
            for (Receipt receipt : receipts) 
            {
                writer.write("\n---");
                writer.newLine();

                String receiptLine = receipt.getNumber() + "#" + receipt.getClient().getNif() + "#" + receipt.getDate();
                writer.write(receiptLine);
                writer.newLine();
    
                for (Product product : receipt.getProducts()) {
                    String productLine = formatProductLine(product);
                    writer.write(productLine);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    private String formatProductLine(Product product) 
    {
        String productLine = 
            product.getCode() + "#" +
            product.getName() + "#" +
            product.getDescription() + "#" +
            product.getQuantity() + "#" +
            product.getUnitPrice() + "#" +
            product.exportDetails();
    
        return productLine;
    }




    private void verifyExistClient(String nif) 
    {
        if (searchClientByNIF(nif) != null) 
        {
            throw new IllegalArgumentException("\nCliente já existente.");
        }
    }

    private Receipt searchReceiptByNumber(long number) 
    {
        for (Receipt receipt : receipts) 
        {
            if (receipt.getNumber() == number) 
            {
                return receipt;
            }
        }
        return null; 
    }

    private Client searchClientByNIF(String nif) {
        for (Client client : clients) {
            if (client.getNif().equals(nif)) {
                return client;
            }
        }
        return null;
    }

    private void loadDataFromArquive() 
    {
        File objFile = new File("Clients_receipts.obj");
        if (objFile.exists()) 
        {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(objFile))) 
            {
                clients = (ArrayList<Client>) ois.readObject();
                receipts = (ArrayList<Receipt>) ois.readObject();
                ois.close();
                System.out.println("Dados carregados do arquivo de objetos.");
            } catch (IOException | ClassNotFoundException e) 
            {
                System.err.println("\nErro ao carregar arquivo de objetos ");
            }
        } else 
        {
            System.out.println("\nArquivo de objetos não encontrado. A descarregar o arquivo de texto.");
            loadTextData(TXT_FILE);
        }
    }

    private void saveDataToArchive() 
    {
        File objFile = new File("Clients_receipts.obj");
        try 
        {
            FileOutputStream fos = new FileOutputStream(objFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(clients);
            oos.writeObject(receipts);
            oos.close();
            System.out.println("\nDados salvos no arquivo de objetos.");
        } catch (IOException e) 
        {
            System.out.println("Erro ao salvar arquivo de objetos, salvando o de texto " + e.getMessage());
        }
    }

    @Override
    public String toString() 
    {
        System.out.println("\n------------------------ Estatísticas -------------------------\n");

        double totalWithouthIVA = 0.0;
        double totalIVA = 0.0;
        int totalProducts = 0;

        for (Receipt receipt : receipts) 
        {
            totalWithouthIVA += receipt.ValueWithoutTax();
            totalProducts += receipt.getProducts().size();
            totalIVA += receipt.calculateTotalIVA();
        }

        String result = "Número de Faturas: " + receipts.size() + "\n";
        result += "Número de Produtos: " + totalProducts + "\n";
        result += "Valor total sem IVA: " + String.format("%.2f", totalWithouthIVA) + "\n";
        result += "Valor total do IVA: " + String.format("%.2f", totalIVA) + "\n";
        result += "Valor total com IVA: " + String.format("%.2f", (totalWithouthIVA + totalIVA)) + "\n";
        result += "\n----------------------------- // ------------------------------\n";

        return result;
    }
}