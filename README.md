# Product Catalogue (MongoDB + Java)

BIT3360: Advanced Databases | Group Assignment
Zambia University College of Technology

## Description
A small product catalogue that stores products as documents in
MongoDB. It demonstrates add, retrieve, update and delete (CRUD)
using a Java console application. Products come in three
categories (Phones, Clothing, Grocery), each with different
specifications, all stored in one collection with no schema changes.

## Group members
|Patrick Simukonda | 2421020 
|Andrew Sichali | 2420953 
|Lukundo Singogo | 
|Patience Chabala | 2420945 

## Features (console menu)
1. Add product
2. List all products
3. Find by SKU
4. Find by category
5. Update price and stock
6. Delete product
0. Exit

## Tools and versions
- MongoDB 
- Java 
- Maven 
- MongoDB Java driver
- MongoDB Compass

## Project structure
Product-catalogue/
├── pom.xml                  Maven dependencies
├── src/main/java/catalogue/
│   ├── Main.java            Runs the demo and menu
│   └── ProductDao.java      MongoDB operations
└── README.md                How to run

## Database details
- Database name: [product-catalogue]
- Collection name: [product]
- Connection string: mongodb://localhost:27017
- Fields: sku, name, category, price, stock, tags, specs
  (specs differ by product, e.g. storage/screen/battery for
  phones, weight/origin for grocery)

## How to run
1. Install Java JDK, Maven and MongoDB, then start MongoDB.
2. Go to the folder where the project is saved (the one with
   pom.xml).
3. Run it using either:
   - IDE: open the folder and run Main.java.
   - Terminal: open a terminal in the folder and run:
     mvn compile exec:java -Dexec.mainClass="catalogue.Main"
4. Use the menu to add, find, update and delete products.
5. Open MongoDB Compass, connect to mongodb://localhost:27017,
   and open the database and collection to see the data.

## Sample data
Sample products are inserted or added
through menu option 1.

## Troubleshooting
- Connection refused: MongoDB is not running. Start it and retry.
- Dependencies not found: run `mvn clean install`.
- Wrong Java version: check with `java -version`.