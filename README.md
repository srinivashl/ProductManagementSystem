# 📦 PRODUCT MANAGEMENT SYSTEM
### A Full-Stack Web Application Using Spring Boot and MySQL

**Developer:** Srinivas H L

**Project Type:** Full-Stack Web Application / College Mini Project

**GitHub Repository:** https://github.com/srinivashl/ProductManagementSystem

**Live Application:** https://productmanagementsystem-production-f4d8dfc2.up.railway.app/

---

# 1. PROJECT INTRODUCTION

The Product Management System is a web-based application developed to manage and maintain product information efficiently.

The application allows users to add, view, update, delete, search, and filter product records. It also provides a dashboard to monitor inventory information, identify low-stock products, and generate product reports.

The system is developed using Java and Spring Boot for backend development, HTML, CSS, Bootstrap, and JavaScript for frontend development, and MySQL for database management.

The application follows a layered architecture, which separates the frontend, controller, service, repository, and database operations.

The main purpose of this project is to demonstrate full-stack application development, REST API implementation, database connectivity, CRUD operations, and cloud deployment.

# 2. PROJECT OBJECTIVES

The main objectives are:

1. To develop a user-friendly product management application.
2. To implement CRUD operations for product information.
3. To store product details in a MySQL database.
4. To develop REST APIs using Spring Boot.
5. To provide an interactive dashboard for inventory monitoring.
6. To implement product searching and filtering.
7. To identify products with low stock.
8. To generate reports based on price, category, and stock quantity.
9. To deploy the application using Railway.
10. To understand frontend and backend integration.

# 3. TECHNOLOGY STACK

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.3.5 | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL 8.0 | Database management |
| HTML5 | Webpage structure |
| CSS3 | Styling |
| Bootstrap 5 | Responsive user interface |
| JavaScript | Frontend functionality |
| Fetch API | Frontend-backend communication |
| Maven | Dependency management |
| Eclipse IDE | Application development |
| Git | Version control |
| GitHub | Source code hosting |
| Railway | Cloud deployment |

# 4. SYSTEM ARCHITECTURE

The application follows a layered architecture.

### Architecture Components

**1. Presentation Layer**

The presentation layer provides the graphical user interface. It is developed using HTML, CSS, Bootstrap, and JavaScript.

Users interact with the application through forms, buttons, tables, and dashboard components.

**2. Controller Layer**

The controller layer handles incoming HTTP requests from the frontend.

It provides REST API endpoints for adding, viewing, updating, deleting, and reporting products.

**3. Service Layer**

The service layer contains the business logic of the application.

It processes product-related operations and communicates with the repository layer.

**4. Repository Layer**

The repository layer handles database operations using Spring Data JPA.

It communicates with the MySQL database to retrieve, save, update, and delete product information.

**5. Database Layer**

The database layer stores product information permanently in MySQL.

### Application Architecture Flow

```text
          USER
            |
            v
      FRONTEND
   HTML / CSS / Bootstrap
       JavaScript
            |
            v
       FETCH API
            |
            v
    REST CONTROLLER
            |
            v
      SERVICE LAYER
       Business Logic
            |
            v
    REPOSITORY LAYER
       Spring Data JPA
            |
            v
       MYSQL DATABASE
```

# 5. PROJECT MODULES

## Module 1: Product Dashboard

The dashboard provides an overview of product inventory.

It displays:

- Total Products
- Total Units in Stock
- Low Stock Items
- Total Categories

The dashboard helps users understand the current inventory status without checking every product individually.

## Module 2: Add Product

This module allows users to insert new products into the database.

The user enters:

- Product Name
- Category
- Price
- Quantity

After submitting the form, the frontend sends a POST request to the backend. The backend validates the information and stores the product in MySQL.

## Module 3: View Products

This module displays all available products in a structured table.

The table includes:

- Product ID
- Product Name
- Category
- Price
- Quantity
- Stock Status
- Actions

Users can view and manage product information from this section.

## Module 4: Edit Product

This module allows users to modify existing product information.

The user selects the edit option, changes the required details, and saves the updated information.

The frontend sends a PUT request to the backend, which updates the corresponding database record.

## Module 5: Delete Product

This module allows users to remove unwanted products.

Before deletion, the application displays a confirmation message to prevent accidental deletion.

After confirmation, the frontend sends a DELETE request to the backend.

## Module 6: Search and Filter

This module helps users find specific products.

Users can:

- Search by product name.
- Search by category.
- Filter products by category.
- Filter products according to stock levels.
- Clear applied filters.

## Module 7: Low Stock Monitoring

This module identifies products with insufficient stock.

The application uses a low-stock threshold of fewer than 5 units.

Products with quantities below this threshold are displayed with a low-stock warning.

## Module 8: Product Reports

The reporting module provides three types of reports.

**1. Products by Minimum Price**

Displays products whose price is greater than or equal to the entered minimum price.

**2. Products by Category**

Displays products belonging to the selected category.

**3. Top Stock Products**

Displays products with the highest stock quantities based on the specified limit.

# 6. DATABASE DESIGN

**Database Name:** `product_management_db`

**Table Name:** `Products`

### Table Structure

| Field Name | Data Type | Description |
|---|---|---|
| ProductID | INT | Primary key, auto increment |
| ProductName | VARCHAR(100) | Product name |
| Category | VARCHAR(50) | Product category |
| Price | DECIMAL(10,2) | Product price |
| Quantity | INT | Available stock quantity |

### SQL Database Creation

```sql
CREATE DATABASE product_management_db;

USE product_management_db;
```

### Table Creation

```sql
CREATE TABLE Products (
    ProductID INT AUTO_INCREMENT PRIMARY KEY,
    ProductName VARCHAR(100),
    Category VARCHAR(50),
    Price DECIMAL(10,2),
    Quantity INT
);
```

### Sample Product Records

```sql
INSERT INTO Products
(ProductName, Category, Price, Quantity)
VALUES
('Laptop', 'Electronics', 55000, 10),
('Mouse', 'Electronics', 800, 3),
('Keyboard', 'Electronics', 1200, 20),
('Mobile', 'Electronics', 25000, 3);
```

# 7. CRUD OPERATIONS

CRUD stands for:

- **Create:** Add a new product.
- **Read:** View product information.
- **Update:** Modify existing product information.
- **Delete:** Remove a product.

### Create Operation

HTTP Method: POST

```text
POST /api/v1/products
```

Example JSON:

```json
{
  "productName": "Laptop",
  "category": "Electronics",
  "price": 55000,
  "quantity": 10
}
```

Expected response: 201 Created.

### Read Operation

HTTP Method: GET

```text
GET /api/v1/products
```

This retrieves all product records.

Expected response: 200 OK.

### Update Operation

HTTP Method: PUT

```text
PUT /api/v1/products/1
```

Example JSON:

```json
{
  "productName": "Laptop",
  "category": "Electronics",
  "price": 60000,
  "quantity": 15
}
```

Expected response: 200 OK.

### Delete Operation

HTTP Method: DELETE

```text
DELETE /api/v1/products/1
```

This removes the product with ID 1.

Expected response: 204 No Content.

# 8. REST API DOCUMENTATION

Base API URL:

```text
/api/v1/products
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/products` | Add product |
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{productId}` | Get product by ID |
| PUT | `/api/v1/products/{productId}` | Update product |
| DELETE | `/api/v1/products/{productId}` | Delete product |
| GET | `/api/v1/products/reports/price?minPrice=100` | Price report |
| GET | `/api/v1/products/reports/category?category=Electronics` | Category report |
| GET | `/api/v1/products/reports/top-stock?limit=5` | Top-stock report |

### HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 404 | Not Found |
| 500 | Internal Server Error |

# 9. VALIDATION AND ERROR HANDLING

The application uses validation to maintain correct product information.

The main validation requirements are:

1. Product name must not be empty.
2. Category must be provided.
3. Price must be greater than zero.
4. Quantity must be zero or greater.
5. Product ID must identify an existing product for update and delete operations.

The application also handles errors such as invalid product information and product records that cannot be found.

# 10. FRONTEND DESIGN

The frontend is developed using HTML5, CSS3, Bootstrap 5, and Vanilla JavaScript.

The interface contains:

- Navigation bar with StockPilot branding.
- Product dashboard.
- Inventory statistics cards.
- Product inventory table.
- Add Product form.
- Edit Product form.
- Delete confirmation.
- Search and filter controls.
- Product reporting section.

The frontend communicates with the backend using JavaScript Fetch API and displays the results dynamically.

# 11. APPLICATION SCREENSHOTS

### 1. Product Dashboard

Displays inventory statistics, product records, stock status, and reporting options.

![Dashboard](screenshots/dashboard.webp)
<img width="1917" height="1198" alt="DASHBOARD" src="https://github.com/user-attachments/assets/4ac5ccce-f9fe-41f3-92ed-cb9306fc9793" />


### 2. Add Product

Allows users to enter product name, category, price, and quantity.

![Add Product](screenshots/add-product.webp)
<img width="1917" height="1198" alt="ADD PRODUCT" src="https://github.com/user-attachments/assets/78ec5db3-1467-4f30-9e0c-750faf8d88bf" />


### 3. Edit Product

Allows users to modify existing product information.

![Edit Product](screenshots/edit-product.webp)
<img width="1920" height="1200" alt="EDIT PRODUCT" src="https://github.com/user-attachments/assets/069e76df-c11d-4c5f-95f8-a623ab2d7601" />


### 4. Delete Product

Displays a confirmation message before deleting a product.

![Delete Product](screenshots/delete-product.webp)
<img width="1920" height="1200" alt="DELETE PRODUCT" src="https://github.com/user-attachments/assets/828f1abd-9394-406e-b1ce-56156d862235" />


# 12. PROJECT EXECUTION

### Prerequisites

- Java JDK 17
- MySQL Server 8.0
- Eclipse IDE
- Maven
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/srinivashl/ProductManagementSystem.git
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Select Maven → Existing Maven Projects.
4. Browse to the project directory.
5. Select the project and click Finish.

### Step 3: Configure MySQL

Create the database:

```sql
CREATE DATABASE product_management_db;
```

Configure the database connection in:

```text
src/main/resources/application.properties
```

Set the correct MySQL username and password. Keep credentials private.

### Step 4: Update Maven Dependencies

Right-click the project and select:

```text
Maven → Update Project
```

### Step 5: Run the Application

Open:

```text
ProductManagementApplication.java
```

Right-click and select:

```text
Run As → Java Application
```

### Step 6: Open the Browser

```text
http://localhost:8080/
```

# 13. CLOUD DEPLOYMENT

The application is deployed on Railway.

**Live Application URL:**

https://productmanagementsystem-production-f4d8dfc2.up.railway.app/

Cloud deployment makes the application accessible through an internet browser without requiring users to run Eclipse locally.

The deployed application depends on its Railway service and database being available.

# 14. ADVANTAGES

1. Easy product management.
2. Centralized storage of product information.
3. Faster product searching.
4. Simple and user-friendly interface.
5. Automatic inventory statistics.
6. Low-stock identification.
7. Reports based on different product conditions.
8. REST API-based communication.
9. Modular backend architecture.
10. Cloud accessibility through deployment.

# 15. LIMITATIONS

1. The current application focuses on basic product inventory management.
2. User authentication and role-based access control are not included in the described feature set.
3. Advanced billing and payment management are outside the current project scope.
4. The application depends on database and server availability.
5. Advanced inventory forecasting is not implemented.

# 16. FUTURE ENHANCEMENTS

The project can be extended with:

- User login and authentication.
- Admin and employee roles.
- Product image uploads.
- Barcode and QR code scanning.
- Automated low-stock notifications.
- Export reports to PDF and Excel.
- Sales and purchase management.
- Inventory history tracking.
- Advanced analytics and charts.
- Email notifications.

# 17. CONCLUSION

The Product Management System successfully demonstrates the development of a full-stack web application using Java, Spring Boot, MySQL, HTML, CSS, Bootstrap, and JavaScript.

It provides essential product management functionalities such as adding, viewing, updating, deleting, searching, and filtering product records.

The dashboard helps users monitor inventory information, while the reporting module provides useful product information based on price, category, and stock quantity.

The project also demonstrates REST API development, database connectivity, layered architecture, Git-based version control, and cloud deployment using Railway.

Overall, this project provides practical experience in developing and deploying a database-driven web application.

# 18. DEVELOPER INFORMATION

**Name:** Srinivas H L

**Project:** Product Management System

**GitHub:** https://github.com/srinivashl/ProductManagementSystem

**Live Demo:** https://productmanagementsystem-production-f4d8dfc2.up.railway.app/

---

⭐ Developed as a Full-Stack Product Management Mini Project.
