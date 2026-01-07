# 🍽️ Restaurant Management System

A full-featured REST API for managing a restaurant's operations, built with Spring Boot 4.0.1.

## ✨ Features

- **🔐 JWT Authentication & Authorization** - Secure token-based authentication with role-based access control
- **👥 User Management** - User registration, login, and role management (USER & ADMIN)
- **📦 Product Management** - CRUD operations for menu items with categories
- **📁 Category Management** - Organize products into categories
- **🛒 Order Management** - Create, view, update, and delete orders with pagination
- **👨‍🍳 Chef Management** - Manage chef profiles and information
- **📧 Contact Information** - Handle customer contact information
- **🌍 Internationalization** - Multi-language support (English, Arabic, German)
- **✅ Input Validation** - Comprehensive validation with detailed error messages
- **📝 JPA Auditing** - Automatic tracking of created/updated dates and users
- **🏗️ Clean Architecture** - Layered architecture with DTOs, Mappers, and Services

## 🛠️ Technology Stack

- **Framework**: Spring Boot 4.0.1
- **Database**: MySQL
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA / Hibernate
- **Mapping**: MapStruct
- **Validation**: Jakarta Validation
- **Build Tool**: Maven
- **Java Version**: 17

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- (Optional) Redis (if you want to enable caching)

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/restaurant-management-system.git
cd restaurant-management-system
```

### 2. Database Setup
Create a MySQL database:
```sql
CREATE DATABASE testdb;
```

### 3. Configuration
Copy `application.properties.example` to `application.properties` and update with your database credentials:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/testdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=your_username
spring.datasource.password=your_password
token.secret=your_secret_key_here
```

### 4. Run the Application
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:9090`

## 📡 API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### Products (USER & ADMIN can view, ADMIN can modify)
- `GET /api/products/all` - Get all products
- `GET /api/products/one/{id}` - Get product by ID
- `GET /api/products/search?keyword={keyword}` - Search products
- `GET /api/products/category/{categoryId}` - Get products by category
- `POST /api/products` - Create product (ADMIN only)
- `PUT /api/products/{id}` - Update product (ADMIN only)
- `DELETE /api/products/{id}` - Delete product (ADMIN only)
- `POST /api/products/bulk-save` - Bulk save products (ADMIN only)
- `DELETE /api/products/bulk-delete?ids=1,2,3` - Bulk delete (ADMIN only)

### Categories (USER & ADMIN can view, ADMIN can modify)
- `GET /api/categories/all` - Get all categories
- `GET /api/categories/one/{id}` - Get category by ID
- `POST /api/categories` - Create category (ADMIN only)
- `PUT /api/categories/{id}` - Update category (ADMIN only)
- `DELETE /api/categories/{id}` - Delete category (ADMIN only)

### Orders (USER & ADMIN)
- `GET /api/orders?page=1&size=10` - Get all orders (paginated)
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create order
- `PUT /api/orders/{id}` - Update order
- `DELETE /api/orders/{id}` - Delete order

### Chefs (USER & ADMIN can view, ADMIN can modify)
- `GET /api/chefs/all` - Get all chefs
- `POST /api/chefs` - Create chef (ADMIN only)
- `PUT /api/chefs/{id}` - Update chef (ADMIN only)
- `DELETE /api/chefs/{id}` - Delete chef (ADMIN only)

### Contact Info (USER & ADMIN can view, ADMIN can modify)
- `GET /api/contact-info/all` - Get all contact info
- `POST /api/contact-info` - Create contact info (ADMIN only)
- `PUT /api/contact-info/{id}` - Update contact info (ADMIN only)
- `DELETE /api/contact-info/{id}` - Delete contact info (ADMIN only)

## 🔑 Authentication

After registering or logging in, you'll receive a JWT token. Include it in subsequent requests:

```
Authorization: Bearer <your_jwt_token>
```

## 👥 User Roles

- **USER**: Can view products, categories, chefs, contact info, and manage their own orders
- **ADMIN**: Full access to all endpoints including create, update, and delete operations

## 🧪 Testing

Run tests:
```bash
./mvnw test
```

## 📝 API Documentation

For detailed API documentation and examples, see [PROJECT_GUIDE.md](PROJECT_GUIDE.md)

## 🏗️ Project Structure

```
src/main/java/com/example/restaurant/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── exception/      # Exception handling
├── mapper/         # MapStruct mappers
├── model/          # Entity models
├── repo/           # JPA repositories
├── security/       # Security configuration
└── service/        # Business logic
```

## 🔒 Security Notes

- Passwords are encrypted using BCrypt
- JWT tokens expire after 24 hours (configurable)
- Role-based access control is enforced on all endpoints
- Input validation is applied to all DTOs

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

Your Name - [Your GitHub](https://github.com/yourusername)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- All contributors and open-source libraries used in this project

