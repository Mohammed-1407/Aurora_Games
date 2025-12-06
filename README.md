# AURORA GAMES - Your Ultimate Game Store

<div align="center">
  <img src="logo.png" alt="AURORA GAMES Logo" width="120"/>
  <p><em>Discover, Explore, and Own the Best Games of All Time</em></p>
</div>

---

A comprehensive full-stack online game store built with Spring Boot, JPA/Hibernate, MySQL, and a modern responsive frontend. Browse and discover the top 100 games of all time with advanced search, filtering, and user account features.

## ✨ Features

### 🎮 Game Catalog
- **100 Top Games**: Curated collection of the best games across all platforms and genres
- **Real Game Data**: Authentic titles, developers, release dates, and cover artwork from IGDB
- **Advanced Search**: Find games by title or developer name instantly
- **Smart Filtering**: Filter by genre, price range, and release date
- **Multiple Sort Options**: Sort by price or popularity
- **Pagination**: Smooth browsing experience with paginated results
- **Real Cover Art**: High-quality game cover images from IGDB database

### 👤 User Management & Social
- **User Registration & Login**: Secure authentication system
- **Personal Wishlist**: Save games for later
- **Game Library**: Track owned games
- **User Reviews**: Rate and review games (1-5 stars)
- **Purchase History**: View all past orders

### 💰 E-Commerce Features
- **Shopping Cart**: Add multiple games to cart
- **Secure Checkout**: Complete purchase flow
- **Order Management**: Track and view orders

### 🛠️ Admin Panel
- **Game Management**: Add, edit, and delete games
- **Inventory Control**: Manage game catalog
- **Content Administration**: Full CRUD operations

## 🚀 Technology Stack

### Backend Technologies
- **Spring Boot 3.3.4** - Modern Java application framework
- **Spring Data JPA** - Database abstraction and persistence
- **Hibernate ORM** - Object-relational mapping
- **MySQL 8.0+** - Reliable relational database
- **Maven 3.8+** - Dependency management and build automation
- **Java 21** - Latest LTS Java version

### Frontend Technologies
- **HTML5** - Semantic markup
- **CSS3** - Modern styling with gradients, animations, and flexbox/grid
- **Vanilla JavaScript** - No frameworks, pure JS for performance
- **REST API Integration** - Fetch API for backend communication
- **Responsive Design** - Mobile-first approach

### Development Environment
- **IntelliJ IDEA** - Primary IDE
- **MySQL Workbench** - Database management and administration
- **Git** - Version control

## 📊 Database Architecture

The application uses a well-structured MySQL database with the following tables:

- **`games`** - Complete game catalog (100 entries)
  - Columns: id, title, developer, description, price, genre, releaseDate, coverImageUrl, popularityScore, averageRating, ratingCount
  
- **`users`** - User accounts and authentication
  - Columns: id, email, password (plain text for demo), role
  
- **`orders`** - Purchase records and history
  - Columns: orderId, userId, totalAmount, createdAt
  
- **`order_items`** - Individual games in each order
  - Columns: order_id, game_id
  
- **`reviews`** - User-submitted game reviews
  - Columns: id, userId, gameId, rating, comment, createdAt
  
- **`user_wishlist`** - Saved games per user
  - Columns: user_id, game_id
  
- **`user_library`** - Owned games per user
  - Columns: user_id, game_id

## 🔌 API Endpoints

### Authentication (`/api/auth`)
```
POST   /api/auth/register          Register a new user account
POST   /api/auth/login             Authenticate and login user
```

### Games Catalog (`/api/games`)
```
GET    /api/games                  Browse games with search/filter/sort
                                   Query Parameters:
                                   - q: search query (title/developer)
                                   - genre: filter by genre
                                   - minPrice, maxPrice: price range
                                   - releasedAfter, releasedBefore: date range
                                   - sort: field to sort by (price/popularity)
                                   - order: sort direction (asc/desc)
                                   - page, size: pagination
```

### User Management (`/api/users`)
```
GET    /api/users/{userId}/wishlist        Get user's wishlist
POST   /api/users/{userId}/wishlist        Add game to wishlist
DELETE /api/users/{userId}/wishlist/{gameId}  Remove from wishlist
GET    /api/users/{userId}/library         Get user's owned games
```

### Shopping & Reviews (`/api`)
```
POST   /api/checkout               Process purchase and create order
POST   /api/reviews                Submit game review
GET    /api/reviews                Get all reviews (optional gameId filter)
```

### Admin Operations (`/api/admin`)
```
POST   /api/admin/games            Add new game to catalog
PUT    /api/admin/games/{gameId}   Update existing game
DELETE /api/admin/games/{gameId}   Remove game from catalog
```

## 💻 Setup Instructions

### Prerequisites
Ensure you have the following installed:
- ☕ **Java 21** (Amazon Corretto 21.0.8 recommended)
  - Download: https://aws.amazon.com/corretto/
  - Verify: `java -version`
  
- 🗄️ **MySQL 8.0+**
  - Download: https://dev.mysql.com/downloads/mysql/
  - Install MySQL Workbench for easier management
  
- 🔨 **Maven 3.8+** (usually bundled with IntelliJ IDEA)
  - Download: https://maven.apache.org/download.cgi
  - Verify: `mvn -version`
  
- 💡 **IntelliJ IDEA** (Community or Ultimate Edition)
  - Download: https://www.jetbrains.com/idea/download/

### Step 1: Database Setup

1. **Start MySQL Server**
   - Open MySQL Workbench
   - Connect to your local MySQL instance

2. **Create Database**
   ```sql
   CREATE DATABASE game_store;
   ```

3. **Configure Database Credentials** (Optional)
   - Open `src/main/resources/application.properties`
   - Update credentials if your MySQL has a password:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/game_store?useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD_HERE
   ```

### Step 2: Build and Run

#### Option A: Using IntelliJ IDEA (Recommended)

1. **Open Project**
   - Launch IntelliJ IDEA
   - Click `File` → `Open`
   - Select the `AURORA GAMES` folder
   - Wait for Maven to download dependencies (check bottom-right status)

2. **Run Application**
   - Navigate to `src/main/java/org/example/Application.java`
   - Right-click on the file
   - Select `Run 'Application.main()'`
   - Alternatively, click the green play button next to the main method

3. **Verify Startup**
   - Check console for "Started Application in X seconds"
   - Application runs on `http://localhost:8080`
   - On first run, 100 games will be automatically seeded into the database

#### Option B: Using Maven Command Line

```bash
# Navigate to project directory
cd path/to/AstraVerse

# Clean and build
mvn clean install

# Run application
mvn spring-boot:run
```

### Step 3: Access the Frontend

1. **Open the Store**
   - Locate `index.html` in the project root
   - Open it directly in your web browser
   - Or navigate to: `file:///path/to/AURORA GAMES/index.html`

2. **Browse Games**
   - The frontend will automatically connect to `http://localhost:8080`
   - You should see all 100 games loaded from the database
   - Try searching, filtering, and sorting!

### Step 4: Testing (Optional)

Run the test suite to verify everything works:

```bash
# In IntelliJ: Right-click on 'src/test/java' → Run 'All Tests'
# Or use Maven:
mvn test
```

## 🎮 Top 100 Games Included

The application comes pre-loaded with 100 of the best games of all time, including:

**Action & Adventure:**
- The Legend of Zelda: Breath of the Wild, Red Dead Redemption 2, The Last of Us Part II, God of War, Ghost of Tsushima, Spider-Man, Uncharted 4

**RPG Masterpieces:**
- The Witcher 3: Wild Hunt, Elden Ring, Dark Souls III, Sekiro, Bloodborne, Skyrim, Mass Effect 2, Baldur's Gate 3, Persona 5 Royal, Final Fantasy XIV

**Indie Gems:**
- Hades, Hollow Knight, Celeste, Cuphead, Dead Cells, Undertale, Inside, Stardew Valley, Terraria

**Strategy & Simulation:**
- Civilization VI, XCOM 2, StarCraft II, Cities: Skylines, The Sims 4, Factorio, RimWorld

**Horror:**
- Resident Evil 4 (Remake), Resident Evil 2 (Remake), Silent Hill 2, Dead Space, Alan Wake 2

**Multiplayer & Competitive:**
- Counter-Strike: Global Offensive, League of Legends, Dota 2, Valorant, Overwatch, Apex Legends, Fortnite, Rocket League

**Sports & Racing:**
- FIFA 24, NBA 2K24, Forza Horizon 5, Gran Turismo 7

**Classic & Legendary:**
- Half-Life 2, Portal 2, BioShock, Minecraft, Journey, Outer Wilds

All games include:
- ✅ Real game titles and developers
- ✅ Accurate release dates
- ✅ Authentic cover artwork from IGDB
- ✅ Proper genre categorization
- ✅ Realistic pricing (including free-to-play titles)

## 🔒 Security & Production Notes

⚠️ **This is a demonstration/educational project. For production deployment:**

1. **Password Security**
   - Currently passwords are stored as plain text
   - Implement bcrypt or Argon2 password hashing
   - Add salt and pepper for additional security

2. **Authentication**
   - Add JWT tokens or session management
   - Implement HTTPS/TLS
   - Add CSRF protection

3. **Database**
   - Use connection pooling (HikariCP)
   - Implement database migrations (Flyway/Liquibase)
   - Regular backups and replication

4. **Payment Processing**
   - Currently simulated - integrate real payment gateway (Stripe, PayPal)
   - PCI DSS compliance
   - Proper transaction handling

5. **API Security**
   - Rate limiting
   - Input validation and sanitization
   - CORS configuration for specific domains

## 📁 Project Structure

```
AstraVerse/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── controller/          # REST API Controllers
│   │   │   │   ├── AdminController.java
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── CheckoutController.java
│   │   │   │   ├── GameController.java
│   │   │   │   ├── ReviewController.java
│   │   │   │   └── UserController.java
│   │   │   ├── model/               # Entity Classes
│   │   │   │   ├── Game.java
│   │   │   │   ├── User.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── Review.java
│   │   │   │   ├── Genre.java       # Enum
│   │   │   │   ├── Role.java        # Enum
│   │   │   │   ├── CartItem.java
│   │   │   │   └── ShoppingCart.java
│   │   │   ├── repository/          # JPA Repositories
│   │   │   │   ├── GameRepository.java
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   └── ReviewRepository.java
│   │   │   ├── service/             # Business Logic
│   │   │   │   ├── StoreService.java
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── AdminService.java
│   │   │   │   └── PaymentProcessor.java
│   │   │   └── Application.java     # Main Class + Data Seeding
│   │   └── resources/
│   │       ├── application.properties  # Configuration
│   │       └── static/              # Static assets (logo, etc.)
│   └── test/java/org/example/       # Test Suite
│       ├── AuthAndUserTests.java
│       ├── CatalogAdminGameTests.java
│       ├── StoreCheckoutAndReviewsTests.java
│       └── StoreIntegrationTest.java
├── index.html                       # Frontend UI
├── logo.png                         # AstraVerse Logo
├── pom.xml                          # Maven Configuration
└── README.md                        # Documentation
```

## 🐛 Troubleshooting

### Database Connection Issues
```
Error: Access denied for user 'root'@'localhost'
```
**Solution:** Update password in `application.properties`

### Port Already in Use
```
Port 8080 is already in use
```
**Solution:** Stop other applications using port 8080 or change port in `application.properties`:
```properties
server.port=8081
```

### Maven Dependencies Not Downloading
**Solution:** 
- Check internet connection
- In IntelliJ: File → Invalidate Caches → Restart
- Delete `.m2/repository` folder and reimport

### Games Not Loading in Frontend
**Solution:**
- Verify backend is running (check console)
- Open browser console (F12) for errors
- Check CORS is enabled in GameController

## 📚 Learning Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [MySQL Tutorial](https://dev.mysql.com/doc/)
- [REST API Best Practices](https://restfulapi.net/)

## 🤝 Contributing

This is an educational project. Feel free to:
- Fork and modify for learning
- Report issues or suggestions
- Share improvements

## 📄 License

This project is for **educational purposes only**. 

Game titles, cover art, and developer names are property of their respective owners and are used here for educational demonstration under fair use.

## 🙏 Acknowledgments

- Game data and cover artwork from [IGDB.com](https://www.igdb.com/)
- Spring Boot and Spring Data JPA teams
- MySQL community
- All game developers whose amazing work is featured

---

<div align="center">
  <strong>Built with ❤️ for gamers by gamers</strong>
  <br>
  <em>AstraVerse - Where Great Games Live</em>
</div>