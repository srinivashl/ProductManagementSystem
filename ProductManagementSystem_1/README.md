# Product Management System

A full-stack Spring Boot + MySQL + HTML/Bootstrap/JavaScript inventory application.

## Requirements
- JDK 17
- Maven (Eclipse Maven integration is sufficient)
- MySQL Server 8.x

## 1. Create the database
Open MySQL 8.0 Command Line Client and run:
```sql
CREATE DATABASE product_management_db;
```
Optional: execute `database/product_management_db.sql` to create the exact table and insert sample rows. Hibernate also creates/updates the table on application startup.

## 2. Configure MySQL password
Open `src/main/resources/application.properties` and replace `CHANGE_ME` in:
`spring.datasource.password=CHANGE_ME`
with the password used by your MySQL `root` account. If your root account has no password, leave the value empty.

## 3. Import into Eclipse
1. Extract the ZIP.
2. Eclipse > File > Import > Maven > Existing Maven Projects.
3. Browse to the extracted `ProductManagementSystem_Complete` root folder (the folder containing `pom.xml`).
4. Select the project and Finish.
5. Right-click project > Maven > Update Project. Wait for dependencies.

## 4. Run
1. Ensure the MySQL Server service is running.
2. In Eclipse open `src/main/java/com/example/productmanagement/ProductManagementApplication.java`.
3. Right-click > Run As > Java Application (or Spring Boot App if the Spring Tools plugin is installed).
4. Wait for `Started ProductManagementApplication`.
5. Open http://localhost:8080/

The frontend is served by Spring Boot from `src/main/resources/static`; do not run `index.html` directly from File Explorer.

## REST API
Base path: `/api/v1/products`

| Method | Path | Result |
|---|---|---|
| POST | `/api/v1/products` | 201 Created |
| GET | `/api/v1/products` | 200 OK |
| GET | `/api/v1/products/{productId}` | 200 OK |
| PUT | `/api/v1/products/{productId}` | 200 OK |
| DELETE | `/api/v1/products/{productId}` | 204 No Content |
| GET | `/api/v1/products/reports/price?minPrice=100` | 200 OK |
| GET | `/api/v1/products/reports/category?category=Electronics` | 200 OK |
| GET | `/api/v1/products/reports/top-stock?limit=5` | 200 OK |

## Example POST JSON
```json
{
  "productName": "Keyboard",
  "category": "Electronics",
  "price": 899.00,
  "quantity": 10
}
```

## Validation and business rules
- Product name and category are required; lengths are limited to the database column sizes.
- Price must be greater than 0.00.
- Quantity must be greater than or equal to 0.
- Low-stock warning is set when quantity is below 5.
- Top-stock report sorts by quantity descending and applies the requested page size (limit).

## Repository methods
- `findByPriceGreaterThanEqual(BigDecimal minPrice)`
- `findByCategoryIgnoreCase(String category)`
- `findTopNByOrderByQuantityDesc(Pageable pageable)` with an explicit JPQL query and Pageable limit.

## Notes
- MySQL Server must be running for the application to use the database.
- `localhost:8080` works on the same computer while the application is running.
