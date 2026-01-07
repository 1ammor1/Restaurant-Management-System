# Restaurant Management System - Complete Guide

## 📋 Project Overview

This is a **Restaurant Management System** built with Spring Boot that provides:
- **User Authentication** (JWT-based)
- **Role-Based Access Control** (USER & ADMIN)
- **Menu Management** (Categories & Products)
- **Order Management**
- **Chef Information Management**
- **Contact Information Management**
- **Redis Caching** for performance optimization
- **Multi-language Support** (English, Arabic, German)

---

## 🏗️ Architecture & Technology Stack

- **Backend**: Spring Boot 4.0.1
- **Database**: MySQL
- **Caching**: Redis
- **Security**: Spring Security + JWT
- **Validation**: Jakarta Validation
- **Mapping**: MapStruct
- **Port**: 9090

---

## 👥 User Roles & Permissions

### **USER Role**
- ✅ Register & Login
- ✅ View all products
- ✅ View product by ID
- ✅ Search products
- ✅ View all categories
- ✅ View category by ID
- ✅ View all chefs
- ✅ View all contact info
- ✅ View all orders (paginated)
- ✅ View order by ID
- ✅ Create orders
- ✅ Update orders
- ✅ Delete orders

### **ADMIN Role**
- ✅ All USER permissions +
- ✅ Create/Update/Delete categories
- ✅ Create/Update/Delete products
- ✅ Create/Update/Delete chefs
- ✅ Create/Update/Delete contact info
- ✅ Bulk operations (save/delete)

---

## 🔄 Application Flow

### **Initialization Flow**
1. Application starts
2. `DataInitializer` creates default roles (USER, ADMIN) if they don't exist
3. Redis cache is configured and ready
4. Database tables are created/updated

### **USER Flow**
```
1. Register → Get account
2. Login → Get JWT token
3. Use token to access:
   - Browse menu (products, categories)
   - Search products
   - View chefs
   - Create/view orders
```

### **ADMIN Flow**
```
1. Register/Login → Get JWT token
2. Use token to:
   - Manage menu (CRUD categories & products)
   - Manage chefs
   - Manage contact info
   - View all orders
   - All USER capabilities
```

---

## 📡 API Endpoints Reference

### **Base URL**: `http://localhost:9090`

---

## 🔐 Authentication Endpoints

### **1. Register User**
- **URL**: `POST /api/auth/register`
- **Auth**: Not required
- **Request Body**:
```json
{
  "username": "john_doe",
  "password": "password123"
}
```
- **Success Response** (201):
```json
{
  "message": "Account created successfully",
  "jwt": null
}
```
- **Error Response** (400):
```json
{
  "message": "Username already exists"
}
```

### **2. Login**
- **URL**: `POST /api/auth/login`
- **Auth**: Not required
- **Request Body**:
```json
{
  "username": "john_doe",
  "password": "password123"
}
```
- **Success Response** (200):
```json
{
  "message": null,
  "jwt": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
- **Error Response** (401):
```json
{
  "message": "Invalid username or password",
  "jwt": null
}
```

---

## 📦 Product Endpoints

### **Get All Products** (USER & ADMIN)
- **URL**: `GET /api/products/all`
- **Auth**: Required (Bearer Token)
- **Headers**: `Authorization: Bearer <token>`
- **Response** (200):
```json
[
  {
    "id": 1,
    "name": "Pizza Margherita",
    "desc": "Classic Italian pizza",
    "imagePath": "/images/pizza.jpg",
    "price": 12.99,
    "categoryId": 1
  }
]
```

### **Get Product by ID** (USER & ADMIN)
- **URL**: `GET /api/products/one/{id}`
- **Auth**: Required
- **Example**: `GET /api/products/one/1`

### **Search Products** (USER & ADMIN)
- **URL**: `GET /api/products/search?keyword=pizza`
- **Auth**: Required

### **Get Products by Category** (USER & ADMIN)
- **URL**: `GET /api/products/category/{categoryId}`
- **Auth**: Required

### **Create Product** (ADMIN ONLY)
- **URL**: `POST /api/products`
- **Auth**: Required (ADMIN role)
- **Request Body**:
```json
{
  "name": "Burger Deluxe",
  "desc": "Delicious burger with all toppings",
  "imagePath": "/images/burger.jpg",
  "price": 15.99,
  "categoryId": 2
}
```

### **Update Product** (ADMIN ONLY)
- **URL**: `PUT /api/products/{id}`
- **Auth**: Required (ADMIN role)
- **Request Body**: Same as create

### **Delete Product** (ADMIN ONLY)
- **URL**: `DELETE /api/products/{id}`
- **Auth**: Required (ADMIN role)
- **Response**: 204 No Content

### **Bulk Save Products** (ADMIN ONLY)
- **URL**: `POST /api/products/bulk-save`
- **Auth**: Required (ADMIN role)
- **Request Body**:
```json
[
  {
    "name": "Product 1",
    "desc": "Description 1",
    "price": 10.99,
    "categoryId": 1
  },
  {
    "name": "Product 2",
    "desc": "Description 2",
    "price": 20.99,
    "categoryId": 1
  }
]
```

### **Bulk Delete Products** (ADMIN ONLY)
- **URL**: `DELETE /api/products/bulk-delete?ids=1,2,3`
- **Auth**: Required (ADMIN role)

---

## 📁 Category Endpoints

### **Get All Categories** (USER & ADMIN)
- **URL**: `GET /api/categories/all`
- **Auth**: Required

### **Get Category by ID** (USER & ADMIN)
- **URL**: `GET /api/categories/one/{id}`
- **Auth**: Required

### **Create Category** (ADMIN ONLY)
- **URL**: `POST /api/categories`
- **Auth**: Required (ADMIN role)
- **Request Body**:
```json
{
  "name": "Main Course",
  "logo": "/logos/main-course.png",
  "flag": "flag-icon"
}
```

### **Update Category** (ADMIN ONLY)
- **URL**: `PUT /api/categories/{id}`
- **Auth**: Required (ADMIN role)

### **Delete Category** (ADMIN ONLY)
- **URL**: `DELETE /api/categories/{id}`
- **Auth**: Required (ADMIN role)

### **Bulk Save Categories** (ADMIN ONLY)
- **URL**: `POST /api/categories/bulk-save`
- **Auth**: Required (ADMIN role)

### **Bulk Delete Categories** (ADMIN ONLY)
- **URL**: `DELETE /api/categories/bulk-delete`
- **Auth**: Required (ADMIN role)

---

## 🍽️ Order Endpoints

### **Get All Orders (Paginated)** (USER & ADMIN)
- **URL**: `GET /api/orders?page=1&size=10`
- **Auth**: Required
- **Query Params**:
  - `page`: Page number (default: 1)
  - `size`: Items per page (default: 10)

### **Get Order by ID** (USER & ADMIN)
- **URL**: `GET /api/orders/{id}`
- **Auth**: Required

### **Create Order** (USER & ADMIN)
- **URL**: `POST /api/orders`
- **Auth**: Required
- **Request Body**:
```json
{
  "code": "ORD-001",
  "totalPrice": 45.99,
  "totalNumber": 3,
  "productIds": [1, 2, 3],
  "userId": 1
}
```

### **Update Order** (USER & ADMIN)
- **URL**: `PUT /api/orders/{id}`
- **Auth**: Required
- **Request Body**: Same as create

### **Delete Order** (USER & ADMIN)
- **URL**: `DELETE /api/orders/{id}`
- **Auth**: Required

---

## 👨‍🍳 Chef Endpoints

### **Get All Chefs** (USER & ADMIN)
- **URL**: `GET /api/chefs/all`
- **Auth**: Required

### **Create Chef** (ADMIN ONLY)
- **URL**: `POST /api/chefs`
- **Auth**: Required (ADMIN role)
- **Request Body**:
```json
{
  "name": "Gordon Ramsay",
  "spec": "Fine Dining",
  "logoPath": "/chefs/gordon.jpg",
  "faceLink": "https://facebook.com/gordon",
  "tweLink": "https://twitter.com/gordon",
  "instaLink": "https://instagram.com/gordon"
}
```

---

## 📧 Contact Info Endpoints

### **Get All Contact Info** (USER & ADMIN)
- **URL**: `GET /api/contact-info/all`
- **Auth**: Required

### **Create Contact Info** (ADMIN ONLY)
- **URL**: `POST /api/contact-info`
- **Auth**: Required (ADMIN role)
- **Request Body**:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "subject": "Inquiry",
  "message": "I have a question about the menu",
  "userId": 1
}
```

---

## 🧪 Postman Testing Guide

### **Step 1: Setup Postman Environment**

Create a new environment in Postman with:
- Variable: `baseUrl` = `http://localhost:9090`
- Variable: `token` = (will be set after login)

---

### **Step 2: Register a USER**

1. **Request**: `POST {{baseUrl}}/api/auth/register`
2. **Body** (raw JSON):
```json
{
  "username": "testuser",
  "password": "password123"
}
```
3. **Expected**: 201 Created with message "Account created successfully"
4. **Save**: Copy the username for login

---

### **Step 3: Register an ADMIN**

**Note**: To create an ADMIN, you need to manually update the database:
```sql
-- After registering, update the user role
UPDATE user_roles ur 
JOIN users u ON ur.user_id = u.id 
JOIN role r ON ur.role_id = r.id 
SET ur.role_id = (SELECT id FROM role WHERE code = 'ADMIN')
WHERE u.username = 'admin_username' AND r.code = 'USER';
```

Or create a user and manually assign ADMIN role in database.

---

### **Step 4: Login**

1. **Request**: `POST {{baseUrl}}/api/auth/login`
2. **Body** (raw JSON):
```json
{
  "username": "testuser",
  "password": "password123"
}
```
3. **Expected**: 200 OK with JWT token
4. **Save**: Copy the `jwt` value and set it in your Postman environment variable `token`

---

### **Step 5: Setup Authorization Header**

In Postman:
1. Go to **Authorization** tab
2. Select **Bearer Token**
3. Enter: `{{token}}`

Or manually add header:
- **Key**: `Authorization`
- **Value**: `Bearer {{token}}`

---

### **Step 6: Test USER Endpoints**

#### **6.1 Get All Products**
- **Request**: `GET {{baseUrl}}/api/products/all`
- **Auth**: Bearer Token
- **Expected**: 200 OK with list of products

#### **6.2 Search Products**
- **Request**: `GET {{baseUrl}}/api/products/search?keyword=pizza`
- **Auth**: Bearer Token

#### **6.3 Get All Categories**
- **Request**: `GET {{baseUrl}}/api/categories/all`
- **Auth**: Bearer Token

#### **6.4 Create Order**
- **Request**: `POST {{baseUrl}}/api/orders`
- **Auth**: Bearer Token
- **Body**:
```json
{
  "code": "ORD-001",
  "totalPrice": 25.99,
  "totalNumber": 2,
  "productIds": [1, 2],
  "userId": 1
}
```

#### **6.5 Get Orders (Paginated)**
- **Request**: `GET {{baseUrl}}/api/orders?page=1&size=10`
- **Auth**: Bearer Token

---

### **Step 7: Test ADMIN Endpoints**

**Note**: Use an ADMIN token for these requests.

#### **7.1 Create Category**
- **Request**: `POST {{baseUrl}}/api/categories`
- **Auth**: Bearer Token (ADMIN)
- **Body**:
```json
{
  "name": "Desserts",
  "logo": "/logos/desserts.png",
  "flag": "dessert-flag"
}
```

#### **7.2 Create Product**
- **Request**: `POST {{baseUrl}}/api/products`
- **Auth**: Bearer Token (ADMIN)
- **Body**:
```json
{
  "name": "Chocolate Cake",
  "desc": "Rich chocolate cake",
  "imagePath": "/images/cake.jpg",
  "price": 8.99,
  "categoryId": 1
}
```

#### **7.3 Update Product**
- **Request**: `PUT {{baseUrl}}/api/products/1`
- **Auth**: Bearer Token (ADMIN)
- **Body**: Same as create (with updated values)

#### **7.4 Delete Product**
- **Request**: `DELETE {{baseUrl}}/api/products/1`
- **Auth**: Bearer Token (ADMIN)
- **Expected**: 204 No Content

#### **7.5 Create Chef**
- **Request**: `POST {{baseUrl}}/api/chefs`
- **Auth**: Bearer Token (ADMIN)
- **Body**:
```json
{
  "name": "Chef Mario",
  "spec": "Italian Cuisine",
  "logoPath": "/chefs/mario.jpg"
}
```

#### **7.6 Create Contact Info**
- **Request**: `POST {{baseUrl}}/api/contact-info`
- **Auth**: Bearer Token (ADMIN)
- **Body**:
```json
{
  "name": "Customer Service",
  "email": "service@restaurant.com",
  "subject": "General Inquiry",
  "message": "Contact us for reservations"
}
```

---

## 🔍 Testing Scenarios

### **Scenario 1: Complete USER Flow**
1. Register → Login → Get Products → Create Order → View Orders

### **Scenario 2: Complete ADMIN Flow**
1. Login (as ADMIN) → Create Category → Create Product → Create Chef → View All

### **Scenario 3: Error Handling**
1. Try to access ADMIN endpoint with USER token → Should get 403
2. Try invalid credentials → Should get 401
3. Try invalid JWT token → Should get 401
4. Try to create product without required fields → Should get 400

### **Scenario 4: Caching Test**
1. Call `GET /api/products/all` multiple times
2. Check Redis: `redis-cli` → `KEYS *` → `GET products::all`
3. Update a product (ADMIN)
4. Call again → Cache should be evicted

---

## 📝 Important Notes

1. **JWT Token Expiration**: Tokens expire after 24 hours (configurable in `application.properties`)
2. **Password Requirements**: Minimum 5 characters
3. **Username Requirements**: 3-50 characters
4. **Cache TTL**: 1 hour (configurable in `RedisConfig`)
5. **Pagination**: Orders endpoint uses 1-based page numbers
6. **Validation**: All DTOs have validation annotations

---

## 🚀 Quick Start Checklist

- [ ] Start MySQL database
- [ ] Start Redis server (`brew services start redis`)
- [ ] Start Spring Boot application
- [ ] Verify roles are created (check logs for "Default USER role created")
- [ ] Register a test user
- [ ] Login and get JWT token
- [ ] Test endpoints with token

---

## 🔧 Troubleshooting

### **403 Forbidden**
- Check if user has correct role
- Verify JWT token is valid
- Check if endpoint requires ADMIN role

### **401 Unauthorized**
- Token might be expired
- Invalid token format
- Missing Authorization header

### **400 Bad Request**
- Check request body format
- Verify required fields are present
- Check validation constraints

---

## 📊 Database Schema Overview

- **users**: User accounts
- **role**: Available roles (USER, ADMIN)
- **user_roles**: Many-to-many relationship
- **category**: Menu categories
- **product**: Menu items
- **orders**: Customer orders
- **order_products**: Order-Product relationship
- **chef**: Chef information
- **contact_info**: Contact information

---

This guide covers all aspects of the Restaurant Management System. Use it as a reference for development and testing!

