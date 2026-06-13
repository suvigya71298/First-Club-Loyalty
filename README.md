# FirstClub Membership Program

A robust backend system for a tiered Membership Program designed for FirstClub. This platform provides subscription-based memberships with tiered benefits, integrated smoothly into the shopping and checkout journey.

## 💡 Key Features

### 1. Membership Plans
- Support for multiple plan durations: **Monthly, Quarterly, and Yearly**.
- Configurable pricing for each plan.

### 2. Membership Tiers & Benefits
- **Tiered System**: Silver, Gold, and Platinum tiers.
- **Configurable Perks**:
    - Free delivery (Standard, Priority).
    - Tier-specific discounts (5%, 10%, 15%).
    - Exclusive deals and early access to sales.
    - Priority support for premium members.
- Benefits are fully configurable via the database.

### 3. Database-Driven Progression Strategy
- Automatic tier upgrades based on user activity:
    - **Order Count**: Minimum number of orders required.
    - **Total Order Value**: Minimum spend required in a month.
    - **User Cohort**: Membership restricted to specific user groups (e.g., 'VIP').
- Eligibility criteria are stored in the database, allowing for dynamic updates without code changes.

### 4. Subscription Management
- Subscribe to a plan and tier.
- Automatic or manual upgrade/downgrade of tiers.
- Cancel subscriptions.
- Track current membership status and expiry.

## 🛠 Technology Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **H2 Database** (In-memory for demo purposes)
- **Lombok**
- **Maven**

## 🚀 Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.6+

### Build and Run
1. Clone the repository.
2. Build the project:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
The application will start on `http://localhost:8080`.

### Database Console
Access the H2 console at `http://localhost:8080/h2-console` with:
- **JDBC URL**: `jdbc:h2:mem:loyaltydb`
- **Username**: `sa`
- **Password**: `password`

## 📡 API Endpoints

### Membership Plans & Tiers
- `GET /api/membership/plans`: List all available membership plans.
- `GET /api/membership/tiers`: List all membership tiers and their benefits.

### Subscriptions
- `POST /api/membership/subscribe`: Subscribe a user to a plan.
- `GET /api/membership/user/{userId}`: Get current subscription details for a user.
- `POST /api/membership/user/{userId}/evaluate`: Evaluate and upgrade/downgrade user tier based on activity.
- `DELETE /api/membership/user/{userId}`: Cancel a subscription.

## 🧪 Testing
Run integration tests to verify the membership flow:
```bash
mvn test
```

## 📈 Optimization
- **Indexing**: Key columns like `userId`, `active` status, and tier `rank` are indexed for high-performance lookups.
- **Modularity**: Clean separation of concerns between Controllers, Services, and Strategy layers.
