# FoodExpress - Spring Boot REST API

A Maven/Java 17, Spring Boot 3.3, Spring Data JPA, Hibernate and MySQL 8 educational backend following the attached FoodExpress case study.

## Folder structure
`src/main/java/com/foodexpress/` contains `controller/`, `entity/`, `repository/`, `service/`, `dto/`, `exception/` and `FoodExpressApplication.java`. Other folders: `src/main/resources/`, `src/test/`, `database/`, `postman/`.

## Run in STS
1. Install JDK 17, Maven, MySQL 8 and Spring Tool Suite.
2. Extract ZIP. In STS choose **File > Import > Maven > Existing Maven Projects** and select the `FoodExpress` folder.
3. Start MySQL and run `database/create_database.sql` (or let JDBC create the database).
4. Set environment variables `DB_USER`, `DB_PASSWORD`, optionally `DB_URL`, or edit `src/main/resources/application.properties` for local use.
5. Maven > Update Project, then **Run As > Spring Boot App**. Alternatively run `mvn spring-boot:run`.
6. Import `postman/FoodExpress.postman_collection.json` in Postman. Base URL is `http://localhost:8080`.

## Example request sequence
1. POST `/api/customers`: `{"name":"Asha","email":"asha@example.test","phone":"9876543210","password":"DemoPass123!"}`
2. POST `/api/restaurants`: `{"name":"Coastal Spice Restaurant","location":"Udupi","contactNumber":"9876543210","active":true}`
3. POST `/api/addresses/customer/1`: `{"houseNumber":"10","street":"Main Road","city":"Udupi","pincode":"576101"}`
4. POST `/api/food-items`: `{"name":"Masala Dosa","description":"Crispy dosa","price":90,"category":"South Indian","available":true,"restaurantId":1}`
5. POST `/api/orders`: `{"customerId":1,"restaurantId":1,"addressId":1,"items":[{"foodItemId":1,"quantity":2}]}`
6. PATCH `/api/orders/1/status?status=CONFIRMED`; GET `/api/orders/customer/1`; PATCH `/api/orders/1/cancel`.

## Important implementation notes
- All six entities and JPA associations are included. Order items retain price snapshots.
- Order placement is `@Transactional` and validates address ownership, active restaurant, item availability and restaurant ownership.
- Status changes follow sequential stages; only PLACED and CONFIRMED orders can be cancelled.
- Customer passwords are BCrypt-hashed and excluded from JSON output.
- Customer and restaurant deletion are restricted when historical orders exist; food item deletion deactivates items to preserve history.
- The project includes pagination for food item listings, category filtering, price range search, and JPQL queries.
- **Training-only**: no authentication/authorization is implemented. Do not deploy publicly without security and production configuration.
- A lightweight unit test is included. Run `mvn test` after dependencies and JDK are available. This environment has not executed a full MySQL-backed integration test.
