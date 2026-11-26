package catalogue;

import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/** Console menu for the product catalogue. */
public class Main {
    public static void main(String[] args) {
        String uri = args.length > 0 ? args[0] : "mongodb://localhost:27017";
        try (ProductDao dao = new ProductDao(uri); Scanner in = new Scanner(System.in)) {
            dao.seed();
            while (true) {
                System.out.println("\n=== Product Catalogue ===");
                System.out.println("1. Add product");
                System.out.println("2. List all products");
                System.out.println("3. Find by SKU");
                System.out.println("4. Find by category");
                System.out.println("5. Update price and stock");
                System.out.println("6. Delete product");
                System.out.println("0. Exit");
                System.out.print("Choose: ");
                String choice = in.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> addProduct(dao, in);
                        case "2" -> dao.findAll().forEach(Main::print);
                        case "3" -> {
                            Document d = dao.findBySku(ask(in, "SKU: "));
                            if (d == null) System.out.println("Not found."); else print(d);
                        }
                        case "4" -> {
                            List<Document> list = dao.findByCategory(ask(in, "Category: "));
                            if (list.isEmpty()) System.out.println("None found.");
                            list.forEach(Main::print);
                        }
                        case "5" -> {
                            String sku = ask(in, "SKU: ");
                            double price = Double.parseDouble(ask(in, "New price: "));
                            int stock = Integer.parseInt(ask(in, "New stock: "));
                            System.out.println(dao.update(sku, price, stock) ? "Updated." : "SKU not found.");
                        }
                        case "6" -> System.out.println(dao.delete(ask(in, "SKU to delete: ")) ? "Deleted." : "SKU not found.");
                        case "0" -> { System.out.println("Goodbye."); return; }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static void addProduct(ProductDao dao, Scanner in) {
        Document p = new Document("sku", ask(in, "SKU: "))
                .append("name", ask(in, "Name: "))
                .append("category", ask(in, "Category: "))
                .append("price", Double.parseDouble(ask(in, "Price: ")))
                .append("stock", Integer.parseInt(ask(in, "Stock: ")));
        List<String> tags = new ArrayList<>(Arrays.asList(ask(in, "Tags (comma separated): ").split("\\s*,\\s*")));
        p.append("tags", tags);
        Document specs = new Document();
        System.out.println("Add specs (e.g. colour = red). Leave key empty to finish.");
        while (true) {
            String key = ask(in, "  Spec name: ");
            if (key.isEmpty()) break;
            specs.append(key, ask(in, "  Value: "));
        }
        p.append("specs", specs);
        dao.create(p);
        System.out.println("Product added.");
    }

    private static String ask(Scanner in, String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static void print(Document d) {
        System.out.println(d.toJson(org.bson.json.JsonWriterSettings.builder().indent(true).build()));
    }
}
