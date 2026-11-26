package catalogue;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

/** Data access: all MongoDB CRUD operations for the products collection. */
public class ProductDao implements AutoCloseable {
    private final MongoClient client;
    private final MongoCollection<Document> products;

    public ProductDao(String uri) {
        client = MongoClients.create(uri);
        products = client.getDatabase("shop").getCollection("products");
        // each product has a unique SKU (our own readable ID)
        products.createIndex(Indexes.ascending("sku"), new IndexOptions().unique(true));
    }

    // CREATE
    public void create(Document product) {
        products.insertOne(product);
    }

    // READ
    public List<Document> findAll() {
        return products.find().into(new ArrayList<>());
    }

    public Document findBySku(String sku) {
        return products.find(eq("sku", sku)).first();
    }

    public List<Document> findByCategory(String category) {
        return products.find(eq("category", category)).into(new ArrayList<>());
    }

    // UPDATE
    public boolean update(String sku, double price, int stock) {
        UpdateResult r = products.updateOne(eq("sku", sku),
                Updates.combine(Updates.set("price", price), Updates.set("stock", stock)));
        return r.getMatchedCount() > 0;
    }

    // DELETE
    public boolean delete(String sku) {
        return products.deleteOne(eq("sku", sku)).getDeletedCount() > 0;
    }

    /** Loads sample data the first time (only if the collection is empty). */
    public void seed() {
        if (products.countDocuments() > 0) return;
        products.insertMany(List.of(
            new Document("sku", "P001").append("name", "Samsung Galaxy A15").append("category", "phone")
                .append("price", 2800.0).append("stock", 15)
                .append("tags", List.of("android", "budget"))
                .append("specs", new Document("storage", "128GB").append("screen", "6.5 in").append("battery", "5000mAh")),
            new Document("sku", "P002").append("name", "Tecno Spark 10").append("category", "phone")
                .append("price", 2100.0).append("stock", 22)
                .append("tags", List.of("android", "budget"))
                .append("specs", new Document("storage", "128GB").append("screen", "6.6 in")),
            new Document("sku", "P003").append("name", "Cotton T-Shirt").append("category", "clothing")
                .append("price", 120.0).append("stock", 60)
                .append("tags", List.of("casual", "summer"))
                .append("specs", new Document("size", "M").append("colour", "Blue").append("material", "Cotton")),
            new Document("sku", "P004").append("name", "Running Shoes").append("category", "clothing")
                .append("price", 650.0).append("stock", 18)
                .append("tags", List.of("sport"))
                .append("specs", new Document("size", "42").append("colour", "Black")),
            new Document("sku", "P005").append("name", "Rice 10kg").append("category", "grocery")
                .append("price", 280.0).append("stock", 40)
                .append("tags", List.of("staple"))
                .append("specs", new Document("weight", "10kg").append("origin", "Zambia"))
        ));
    }

    @Override
    public void close() {
        client.close();
    }
}
