# EstateHub

[![Java](https://img.shields.io/badge/Java-8%2B-orange?style=flat-square&logo=java)](https://www.java.com/)
[![MySQL](https://img.shields.io/badge/MySQL-5.7%2B-blue?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg?style=flat-square)](LICENSE)

A comprehensive **Java-based Real Estate Management System** for buying, selling, and managing properties across multiple cities in Gujarat. EstateHub provides a complete platform for customers (buyers/sellers) and administrators to manage property transactions, loans, and real estate operations efficiently.

## 📋 Table of Contents

- [Features](#features)
- [System Architecture](#system-architecture)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [Database Configuration](#database-configuration)
- [Core Modules](#core-modules)
- [User Roles & Workflows](#user-roles--workflows)
- [Cities & Properties](#cities--properties)
- [Usage Guide](#usage-guide)
- [Development](#development)
- [File Structure](#file-structure)
- [Contributing](#contributing)
- [License](#license)

---

## 🌟 Features

### **For Customers (Buyers/Sellers)**

#### Buyer Features
- ✅ User registration & authentication via email
- ✅ Browse properties across multiple cities
- ✅ View cheapest properties in selected city
- ✅ Search properties by budget range
- ✅ View detailed property information (price, area, facilities)
- ✅ Download property images & photos
- ✅ Property selection & purchase process
- ✅ Home loan application with multiple banks
- ✅ Transaction management & payment processing
- ✅ Email confirmation after purchase
- ✅ View purchase history & committed properties

#### Seller Features
- ✅ List residential, commercial, or industrial properties
- ✅ Property details management (name, address, price, area)
- ✅ Facility listing (swimming pool, gym, parking, etc.)
- ✅ Upload property images
- ✅ Track property sales & status
- ✅ View transaction details

### **For Administrators**

- ✅ Admin authentication with role-based access
- ✅ Add & manage property listings
- ✅ Delete properties from system
- ✅ View sold properties with buyer details
- ✅ View committed properties (under negotiation)
- ✅ Manage multiple admin accounts
- ✅ View customer contact details
- ✅ Monitor loan requests & details
- ✅ Get property count statistics by city
- ✅ Access to all transaction data

### **System Features**

- ✅ Multi-city property management (5 cities supported)
- ✅ Real-time property search & filtering
- ✅ Bank integration for home loans
  - Saurastra Bank (8.75% interest)
  - HDFC Bank (9.75% interest)
  - Karnavati Bank (8.95% interest)
- ✅ File operations for image management
- ✅ Email notifications via Gmail
- ✅ Transaction logging & audit trails
- ✅ Data structure optimization (HashMap, ArrayList)
- ✅ Input validation & error handling

---

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    EstateHub                            │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌──────────────┐    ┌──────────────┐    ┌─────────┐  │
│  │   Customer   │    │    Admin     │    │ Seller  │  │
│  │   (Buyer)    │────│   Module     │────│ Module  │  │
│  └──────────────┘    └──────────────┘    └─────────┘  │
│         │                  │                   │        │
│         └──────────────────┼───────────────────┘        │
│                            │                            │
│         ┌──────────────────┴─────────────────┐          │
│         │                                    │          │
│    ┌─────────────────┐        ┌──────────────────┐    │
│    │  Transaction    │        │   Property       │    │
│    │  (Loan Module)  │────────│  Management      │    │
│    └─────────────────┘        └──────────────────┘    │
│         │                            │                  │
│         └────────────┬───────────────┘                  │
│                      │                                  │
│         ┌────────────▼──────────────┐                  │
│         │   Database Layer (JDBC)   │                  │
│         │   - MySQL Connection      │                  │
│         │   - CRUD Operations       │                  │
│         │   - Query Execution       │                  │
│         └────────────┬──────────────┘                  │
│                      │                                  │
│         ┌────────────▼──────────────┐                  │
│         │   Utility Modules         │                  │
│         │   - Email Service         │                  │
│         │   - File Management       │                  │
│         │   - Data Structures       │                  │
│         └───────────────────────────┘                  │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## 🔧 Tech Stack

| Component | Technology |
|-----------|------------|
| **Language** | Java 8 or higher |
| **Database** | MySQL 5.7+ |
| **JDBC Driver** | MySQL JDBC Connector |
| **Data Structures** | HashMap, ArrayList, Arrays |
| **Email Service** | Gmail SMTP |
| **IDE** | IntelliJ IDEA / Eclipse / NetBeans |
| **Build Tool** | Maven (optional) / Gradle (optional) |
| **File I/O** | Java File Operations |

---

## 📦 Installation & Setup

### Prerequisites
- Java 8 or higher installed
- MySQL Server 5.7 or higher running
- JDBC MySQL Connector JAR file
- Gmail account with App Password enabled (for email service)
- IDE (IntelliJ IDEA, Eclipse, or NetBeans)

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd EstateHub-main
```

### Step 2: Set Up MySQL Database
```bash
# Open MySQL Command Line or MySQL Workbench
mysql -u root -p

# Create database
CREATE DATABASE real_estate;

# Use database
USE real_estate;

# Import schema (run the provided SQL script)
# Or create tables manually (see Database Configuration section)
```

### Step 3: Configure Database Connection
Update the database credentials in `Connection/Connection.java` or `realestate/Admin.java`:

```java
String url = "jdbc:mysql://localhost:3307/real_estate";
String user = "root";
String pass = "your_password";
```

### Step 4: Add JDBC Driver
1. Download MySQL JDBC Connector from [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/)
2. Add the JAR file to your project's classpath:
   - **IntelliJ**: File → Project Structure → Libraries → Add JAR
   - **Eclipse**: Project → Properties → Java Build Path → Add External JARs
   - **NetBeans**: Right-click Project → Properties → Libraries → Add JAR

### Step 5: Configure Gmail for Email Service
1. Enable 2-factor authentication on your Gmail account
2. Generate an [App Password](https://myaccount.google.com/apppasswords)
3. Update credentials in `mail/GmailSender.java`:
```java
private static final String EMAIL = "your-email@gmail.com";
private static final String PASSWORD = "your-app-password";
```

### Step 6: Compile & Run
```bash
# Compile all Java files
javac -d bin *.java realestate/*.java dbms/*.java Transaction/*.java mail/*.java Msg/*.java FileConcate/*.java Connection/*.java

# Run the main application
java -cp bin realestate.RealEstate
```

Or use your IDE's Run button for convenience.

---

## 🗄️ Database Configuration

### Database Connection Details
```
URL: jdbc:mysql://localhost:3307/real_estate
User: root
Password: (your MySQL password)
Port: 3307 (default: 3306)
```

### Core Tables Schema

#### 1. **customer** Table
Stores customer/buyer information
```sql
CREATE TABLE customer (
    customerId INT PRIMARY KEY AUTO_INCREMENT,
    cName VARCHAR(100) NOT NULL,
    cEmail VARCHAR(100) UNIQUE NOT NULL,
    cPhone VARCHAR(15) NOT NULL,
    cAddress VARCHAR(255),
    cCity VARCHAR(50),
    cState VARCHAR(50),
    cCountry VARCHAR(50),
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### 2. **City-wise Property Tables**
Each city has its own table for properties (Ahmedabad, Rajkot, Surat, Vadodara, Bhavnagar)

```sql
CREATE TABLE ahmedabad (
    rId INT PRIMARY KEY AUTO_INCREMENT,
    rName VARCHAR(100) NOT NULL,          -- Property name (Residential/Commercial/Industrial)
    rAddress VARCHAR(255) NOT NULL,       -- Address
    rPrice DOUBLE NOT NULL,               -- Price in rupees
    rArea VARCHAR(100) NOT NULL,          -- Area size
    rFacility VARCHAR(255),               -- Facilities (parking, gym, pool)
    rPath VARCHAR(500),                   -- Path to image file
    rStatus VARCHAR(50) DEFAULT 'available',  -- available/sold/committed
    addedBy INT,                          -- Admin who added
    addedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (addedBy) REFERENCES admin(adminId)
);

-- Create similar tables for rajkot, surat, vadodara, bhavnagar
```

#### 3. **admin** Table
Stores admin user information
```sql
CREATE TABLE admin (
    adminId INT PRIMARY KEY AUTO_INCREMENT,
    aName VARCHAR(100) NOT NULL,
    aEmail VARCHAR(100) UNIQUE NOT NULL,
    aPhone VARCHAR(15) NOT NULL,
    aPassword VARCHAR(100) NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert default admins
INSERT INTO admin (aName, aEmail, aPhone, aPassword) VALUES
('Saloni', 'sgorsiya@gmail.com', '9429769132', 'gorsiya@s'),
('Husain', 'haghariya@gmail.com', '6353986953', 'aghariya@h'),
('Naimish', 'ngondaliya@gmail.com', '7984087441', 'gondaliya@n');
```

#### 4. **loan** Table
Tracks home loan applications and details
```sql
CREATE TABLE loan (
    loanId INT PRIMARY KEY AUTO_INCREMENT,
    customerId INT NOT NULL,
    propertyId INT NOT NULL,
    bankName VARCHAR(100) NOT NULL,
    loanAmount DOUBLE NOT NULL,
    interestRate DOUBLE NOT NULL,
    loanTerm INT NOT NULL,                -- Term in years
    monthlyEMI DOUBLE NOT NULL,
    status VARCHAR(50) DEFAULT 'pending',
    applicationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    approvedDate DATETIME,
    FOREIGN KEY (customerId) REFERENCES customer(customerId)
);
```

#### 5. **transaction** Table
Records all property purchase transactions
```sql
CREATE TABLE transaction (
    transactionId INT PRIMARY KEY AUTO_INCREMENT,
    customerId INT NOT NULL,
    propertyId INT NOT NULL,
    city VARCHAR(50) NOT NULL,
    propertyName VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    paymentMethod VARCHAR(50),            -- cash/loan/both
    transactionDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) DEFAULT 'completed',
    FOREIGN KEY (customerId) REFERENCES customer(customerId)
);
```

---

## 📂 Project Structure

```
EstateHub/
├── realestate/                      # Core real estate module
│   ├── RealEstate.java             # Entry point, login/registration
│   ├── Customer.java               # Customer main menu & flow
│   ├── Buyer.java                  # Buyer operations (search, browse)
│   ├── Seller.java                 # Seller operations (list property)
│   ├── Admin.java                  # Admin operations & authentication
│   ├── AdminData.java              # Admin data model
│   ├── City.java                   # City management & property listings
│   ├── Details.java                # Property details model
│   └── Property.java               # Property CRUD operations
│
├── Transaction/                     # Transaction & Loan module
│   ├── Transaction.java            # Main transaction processing
│   ├── Transactions.java           # Transaction utilities
│   └── Loan.java                   # Home loan management
│
├── dbms/                            # Database management & queries
│   └── dbms.java                   # DBMS operations
│       ├── Sales_Data()            # Fetch property sales data
│       ├── LowestPriceDynamicFetcher()  # Find cheapest properties
│       ├── SearchPropertiesByBudget()   # Budget-based search
│       ├── ShowAllPropertiesPrices()    # List all properties
│       ├── countPropertiesByCity()      # Property statistics
│       ├── getContacts()            # Customer contact retrieval
│       └── [More utility methods]
│
├── Connection/                      # Database connectivity
│   └── Connection.java             # JDBC connection management
│       └── CreateConnection class  # Connection pool utilities
│
├── mail/                            # Email service module
│   └── GmailSender.java            # Gmail SMTP integration
│
├── Ds/                              # Data Structures (Binary Search Tree)
│   └── Ds.java                     # Property BST implementation
│
├── details/                         # Property details handling
│   └── Details.java                # Property metadata storage
│
├── FileConcate/                     # File operations
│   └── FileMerger.java             # File merging utilities
│
├── Msg/                             # UI & Messages
│   └── SplashScreen.java           # Splash screen display
│
└── Main.java                        # Java project template (not used)
```

---

## 🎯 Core Modules

### 1. **RealEstate Module** (`realestate/`)

**Main Entry Point**: `RealEstate.java`

**Key Methods**:
- `register()` - New user registration with email & phone validation
- `login(String emailID)` - Customer login with email authentication
- `main()` - Application entry point with splash screen

**Flow**:
```
Start → Email Validation → Login/Register → Customer Menu → Buyer/Seller
```

### 2. **Customer Module** (`realestate/Customer.java`)

**Main Process**: `process()` - Central menu for customer operations

**Features**:
- View admin details
- Select buyer or seller role
- Choose city for operations
- Access transaction management
- Email notifications

**Menu Options**:
1. View Admin Details
2. Connect as Buyer/Seller
3. Exit

### 3. **Buyer Module** (`realestate/Buyer.java`)

**Core Methods**:
- `buyer(String cityName)` - Main buyer operations
- Browse all properties in selected city
- View cheapest properties
- Search by budget range
- Select property by ID
- Download property images

**Property Menu Options**:
1. View Cheapest Property (Per City)
2. Search Property by Budget
3. Show All Properties Prices & ID
4. Exit

### 4. **Admin Module** (`realestate/Admin.java`)

**Authentication**: 
- Email & password verification
- Pre-configured admin accounts (3 default admins)
- Session management

**Admin Features**:
1. View Admin Details
2. Add New Admin
3. Add Property
4. Delete Property
5. View Sold Properties
6. View Committed Properties
7. View Loan Details
8. View Property Count by City
9. View Customer Contacts
10. Exit

**Key Methods**:
- `connectAsAdmin()` - Admin authentication
- `addProperty()` - Add new property listing
- `deleteProperty()` - Remove property from system
- `viewAdminData()` - Display admin information
- `viewLoanDetail()` - Show loan applications

### 5. **Transaction Module** (`Transaction/Transaction.java`)

**Features**:
- **Loan Processing**: Create home loans with 3 bank options
- **Interest Rates**:
  - Saurastra Bank: 8.75%
  - HDFC Bank: 9.75%
  - Karnavati Bank: 8.95%
- **Loan Calculation**: EMI computation, loan term selection
- **Database Logging**: Store loan requests in database
- **Status Tracking**: Pending → Approved workflow

**Key Methods**:
- `createLoan(String cityName)` - Initialize loan process
- `calculateEMI()` - Compute monthly EMI
- `saveLoanToDB()` - Persist loan data

### 6. **Database Module** (`dbms/dbms.java`)

**Core Operations**:

```java
Sales_Data(String cityName, String propertyName)
├── Fetch property details from city table
├── Display property information
├── Download property image
├── Verify property type
└── Store in HashMap for processing

LowestPriceDynamicFetcher()
├── Query all properties in city
├── Sort by price
└── Display minimum price property

SearchPropertiesByBudget()
├── Get budget from user
├── Filter properties by price range
└── Display matching properties

ShowAllPropertiesPrices()
├── Display all properties with IDs
└── Show prices and details

countPropertiesByCity()
├── Count properties per city
└── Display statistics

getContacts()
├── Fetch all customer emails
├── Display customer details
└── Export to file
```

### 7. **Connection Module** (`Connection/Connection.java`)

**Purpose**: Centralized database connectivity

```java
CreateConnection
├── connectDatabase() - Establish MySQL connection
├── getConnection() - Return active connection
├── closeConnection() - Release database connection
└── Static connection object (con)
```

### 8. **Email Module** (`mail/GmailSender.java`)

**SMTP Configuration**:
- Server: smtp.gmail.com
- Port: 587
- TLS: Enabled
- Authentication: App Password required

**Features**:
- Send confirmation emails after purchase
- Transaction receipts
- Loan approval notifications
- Admin notifications

### 9. **File Management Module** (`FileConcate/FileMerger.java`)

**Operations**:
- Download property images from database paths
- Merge multiple property files
- Create consolidated property reports
- Image storage management

---

## 👥 User Roles & Workflows

### **Customer (Buyer) Workflow**

```
1. Start Application
   ↓
2. Enter Email (new or existing)
   ↓
3. Register/Login
   ↓
4. Main Menu
   ├─ View Admin Details
   └─ Select Buyer Role
      ↓
5. Choose City
   ├─ Ahmedabad
   ├─ Rajkot
   ├─ Surat
   ├─ Vadodara
   └─ Bhavnagar
      ↓
6. View Properties
   ├─ View Cheapest
   ├─ Search by Budget
   └─ Show All Properties
      ↓
7. Select Property
   ├─ View Details
   └─ Download Image
      ↓
8. Enter Customer Details
   ├─ Name
   ├─ Phone
   ├─ Address
   └─ Save to Database
      ↓
9. Process Transaction
   ├─ Apply for Loan (optional)
   │  ├─ Choose Bank
   │  ├─ Enter Loan Amount
   │  └─ Calculate EMI
   └─ Confirm Purchase
      ↓
10. Send Confirmation Email
    ↓
11. Mark Property as Sold
```

### **Seller Workflow**

```
1. Login to System
   ↓
2. Select Seller Role
   ↓
3. Choose City & Property Type
   ├─ Residential
   ├─ Commercial
   └─ Industrial
      ↓
4. Enter Property Details
   ├─ Name
   ├─ Address
   ├─ Price
   ├─ Area
   ├─ Facilities
   └─ Upload Image
      ↓
5. Save to Database
   ↓
6. Confirm Listing
```

### **Admin Workflow**

```
1. Start Application
   ↓
2. Enter Admin Email
   ↓
3. Admin Login (Email + Password)
   ├─ Verify against admin list
   └─ Authenticate
      ↓
4. Admin Dashboard
   ├─ View Admin Details
   ├─ Add New Admin
   ├─ Property Management
   │  ├─ Add Property
   │  └─ Delete Property
   ├─ Sales Reports
   │  ├─ View Sold Properties
   │  └─ View Committed Properties
   ├─ Loan Tracking
   │  └─ View Loan Details
   ├─ Analytics
   │  ├─ Property Count by City
   │  └─ Customer Contacts
   └─ Exit
```

---

## 🏙️ Cities & Properties

### **Supported Cities**
1. **Ahmedabad** - Gujarat's largest city
2. **Rajkot** - Industrial hub
3. **Surat** - Diamond capital
4. **Vadodara** - Educational center
5. **Bhavnagar** - Coastal city

### **Property Types**
1. **Residential**
   - Apartments
   - Villas
   - Bungalows
   - Townhouses

2. **Commercial**
   - Office Spaces
   - Retail Shops
   - Showrooms
   - Co-working Spaces

3. **Industrial**
   - Warehouses
   - Manufacturing Units
   - Logistics Centers
   - Industrial Parks

### **Property Information**
Each property stores:
- **Property ID** (rId)
- **Name/Type** (rName)
- **Address** (rAddress)
- **Price** (rPrice)
- **Area Size** (rArea)
- **Facilities** (rFacility) - parking, gym, swimming pool, security, etc.
- **Image Path** (rPath)
- **Status** (rStatus) - available, sold, committed

---

## 📖 Usage Guide

### **For First-Time Users (Buyers)**

#### 1. Launch Application
```bash
java realestate.RealEstate
```
You'll see a splash screen and welcome message.

#### 2. Register New Account
```
Enter your Email: your-email@gmail.com
Enter choice: 1 (Register)
Enter First Name: John
Enter Last Name: Doe
Enter Mobile Number: 9876543210 (must start with 6-9)
```

#### 3. Browse Properties
```
Choose City: 2 (Rajkot)
Property Menu:
  1. View Cheapest Property → Shows lowest price property
  2. Search by Budget → Enter amount range
  3. Show All Properties → Lists all with prices
```

#### 4. Purchase Property
```
Select Property ID from list
Customer Details:
  - Name: Auto-filled from registration
  - Phone: Auto-filled from registration
  - Address: Enter new address if different
Property Image: Downloads automatically
```

#### 5. Loan Application (Optional)
```
Do you need a loan? Yes/No
Choose Bank:
  1. Saurastra Bank (8.75%)
  2. HDFC Bank (9.75%)
  3. Karnavati Bank (8.95%)
Enter Loan Amount: 5000000
Enter Loan Term (years): 15
EMI Calculated: ₹ (auto-calculated)
```

#### 6. Confirmation
Confirmation email sent to registered email address.

### **For Admin Users**

#### 1. Admin Login
```
Enter Email: sgorsiya@gmail.com (admin email)
System detects admin account
Enter Password: gorsiya@s
```

#### 2. Admin Operations

**Add Property**:
```
Choose City: 1 (Ahmedabad)
Property Type: 1 (Residential)
Property Name: Luxury Apartment
Address: ABC Road, Ahmedabad
Price: 5000000
Area: 2000 sq.ft
Facilities: Parking, Gym, Swimming Pool
Image Path: /images/property1.jpg
→ Property added successfully
```

**Delete Property**:
```
Choose City: 1 (Ahmedabad)
Enter Property ID to delete: 5
→ Property deleted from database
```

**View Sold Properties**:
```
→ Displays all properties with status='sold'
Shows buyer details, price, date
```

**View Loan Details**:
```
→ Lists all loan applications
Shows applicant name, loan amount, bank, interest rate
```

---

## 🛠️ Development

### Compiling the Project

#### Using IDE (IntelliJ IDEA)
1. Open project in IntelliJ
2. File → Project Structure → SDKs → Add Java SDK
3. Right-click project → Rebuild Project
4. Run → Run 'RealEstate'

#### Using IDE (Eclipse)
1. File → Import → Existing Projects into Workspace
2. Right-click project → Configure Build Path → Add JARs
3. Right-click project → Run As → Java Application

#### Command Line Compilation
```bash
# Navigate to project root
cd EstateHub-main

# Create bin directory
mkdir -p bin

# Compile all Java files
javac -d bin -cp .:mysql-connector-java.jar \
  realestate/*.java \
  Transaction/*.java \
  dbms/*.java \
  mail/*.java \
  Connection/*.java \
  Msg/*.java \
  FileConcate/*.java \
  Ds/*.java \
  details/*.java

# Run application
java -cp bin:mysql-connector-java.jar realestate.RealEstate
```

### Running Tests

Create test classes for verification:
```java
// TestBuyerFlow.java
public class TestBuyerFlow {
    public void testPropertySearch() {
        // Test property search functionality
    }
    
    public void testBudgetFilter() {
        // Test budget-based filtering
    }
}
```

### Adding New Features

**Add New City**:
1. Create new table in MySQL (same schema as existing cities)
2. Update `dbms.java` tableName switch case
3. Update `City.java` to include new city option
4. Update `Customer.java` chooseCity() method

**Add New Property Type**:
1. Add property type option in `Buyer.java`
2. Update database schema if needed
3. Add corresponding handling in `Sales_Data()`

**Add Email Notification**:
1. Update `mail/GmailSender.java`
2. Add new email template
3. Call from `Transaction.java` or `Customer.java`

---

## 📁 File Structure Overview

### **Core Classes Breakdown**

| File | Lines | Purpose |
|------|-------|---------|
| `realestate/RealEstate.java` | ~150 | Entry point, login/register |
| `realestate/Customer.java` | ~411 | Customer main menu |
| `realestate/Buyer.java` | ~237 | Buyer operations |
| `realestate/Admin.java` | ~368 | Admin management |
| `Transaction/Transaction.java` | ~239 | Loan & transactions |
| `dbms/dbms.java` | ~495 | Database operations |
| `mail/GmailSender.java` | ~100 | Email service |
| `Connection/Connection.java` | ~50 | JDBC connectivity |
| **Total** | **~2000** | Complete system |

### **Class Responsibilities**

```
RealEstate.java
├── User Authentication
├── Email Validation
└── Main Menu Routing

↓

Customer.java
├── Customer Menu
├── Buyer Selection
├── Seller Selection
└── Transaction Initiation

↓

Buyer.java / Seller.java
├── View Properties
├── Search Filters
├── Selection Process
└── Details Entry

↓

dbms.java
├── Database Queries
├── Property Fetching
├── Search Implementation
└── File Operations

↓

Transaction.java
├── Loan Processing
├── Payment Management
└── Database Updates

↓

GmailSender.java
├── Email Configuration
├── Template Sending
└── Notification Delivery
```

---

## 🔐 Security Considerations

### Current Implementation
- Email validation (must end with @gmail.com)
- Phone number validation (10 digits, start with 6-9)
- Admin password authentication
- SQL Prepared Statements (prevents SQL injection)

### Recommended Improvements
- Hash admin passwords (BCrypt, SHA-256)
- Implement session management
- Add HTTPS for email credentials
- Encrypt sensitive data in database
- Input sanitization for all user inputs
- Rate limiting for authentication attempts
- Use environment variables for credentials

---

## 🚀 Deployment Considerations

### Development vs. Production

**Development**:
- SQLite for lightweight testing
- Console-based email (print to stdout)
- Debug mode enabled
- Local database connection

**Production**:
- MySQL with proper backups
- Real Gmail SMTP server
- SSL/TLS for database connection
- Error logging to file
- Separate credentials file (.env)
- Connection pooling

### Environment Configuration
```properties
# Create config.properties
db.url=jdbc:mysql://localhost:3307/real_estate
db.user=root
db.password=secure_password
gmail.email=your-email@gmail.com
gmail.password=app-specific-password
```

---

## ❓ FAQ

**Q: How do I change the database port?**  
A: Update the port in `Connection.java` or `Admin.java` from `3307` to your MySQL port (usually `3306`).

**Q: Can I add more cities?**  
A: Yes! Create a new table in MySQL for the city and update the switch case in `dbms.java`.

**Q: How do I reset a customer account?**  
A: Delete the customer record from the `customer` table via MySQL command line or MySQL Workbench.

**Q: Why aren't emails being sent?**  
A: Check Gmail credentials and ensure app password is generated. Verify SMTP settings in `GmailSender.java`.

**Q: Can I modify admin credentials?**  
A: Yes, update the `adminList` ArrayList in `Admin.java` constructor or insert new records in the `admin` table.

**Q: How do I backup the database?**  
```bash
mysqldump -u root -p real_estate > backup.sql
```

**Q: How do I restore from backup?**  
```bash
mysql -u root -p real_estate < backup.sql
```

---

## 📝 Sample Data

### Default Admin Accounts
| Email | Password | Name | Phone |
|-------|----------|------|-------|
| sgorsiya@gmail.com | gorsiya@s | Saloni | 9429769132 |
| haghariya@gmail.com | aghariya@h | Husain | 6353986953 |
| ngondaliya@gmail.com | gondaliya@n | Naimish | 7984087441 |

### Bank Information
| Bank Name | Interest Rate | Remarks |
|-----------|---------------|---------|
| Saurastra Bank | 8.75% | Lowest rate |
| HDFC Bank | 9.75% | Most popular |
| Karnavati Bank | 8.95% | Mid-range option |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

### Code Style Guidelines
- Use camelCase for variable names
- Use UPPERCASE for constants
- Add comments for complex logic
- Keep methods focused and concise
- Use meaningful method and variable names

---

## 📄 License

This project is licensed under the MIT License. See the LICENSE file for details.

---

## 🎓 Learning Outcomes

Building EstateHub helped achieve:
- ✅ Object-Oriented Programming (OOP) concepts
- ✅ Database connectivity with JDBC
- ✅ Data Structures (HashMap, ArrayList, BST)
- ✅ File I/O operations
- ✅ Email integration
- ✅ SQL query writing
- ✅ Exception handling
- ✅ Input validation
- ✅ User authentication
- ✅ Menu-driven application design

---

## 📞 Support

For issues or questions:
1. Check the FAQ section above
2. Review the code comments in Java files
3. Create an issue in the repository
4. Contact the development team

---

## 👏 Acknowledgments

- Java documentation & tutorials
- MySQL best practices
- Stack Overflow community
- Data structures & algorithms resources

---

## 📈 Future Enhancements

- [ ] Web-based GUI using Java Swing/JavaFX
- [ ] REST API implementation
- [ ] Mobile app integration
- [ ] Advanced search filters
- [ ] Property ratings & reviews
- [ ] Virtual property tours
- [ ] Payment gateway integration
- [ ] Property insurance recommendations
- [ ] Advanced analytics dashboard
- [ ] Multi-language support

---

**Last Updated**: December 2025  
**Version**: 1.0.0  
**Status**: Production Ready  
**First Java Project**: ✅ Successfully Completed
