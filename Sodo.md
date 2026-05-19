# Auction System Class Diagram

```mermaid
classDiagram
    %% ========================
    %% ABSTRACT BASE
    %% ========================
    class Entity {
        <<abstract>>
        -int id
        +getId() int
        +setId(int id) void
    }

    %% ========================
    %% USER HIERARCHY
    %% ========================
    class User {
        <<abstract>>
        -String name
        -String email
        -String passwordHash
        -Role role
        -Status status
        -String createdAt
        +isActive() boolean
        +toString() String
    }

    class Admin {
        +Admin()
    }

    class Seller {
        +Seller()
    }

    class Bidder {
        +Bidder()
    }

    %% ENUMS
    class Role {
        <<enumeration>>
        ADMIN
        SELLER
        BIDDER
        +fromString(String value)$
    }

    class Status {
        <<enumeration>>
        ACTIVE
        BANNED
        +fromString(String value)$
    }

    %% ========================
    %% PRODUCT
    %% ========================
    class Product {
        -int id
        -String name
        -String description
        -String category
        -String condition
        -String imagePath
        -int sellerId
        -String sellerName
        +getCategoryEmoji() String
    }

    %% ========================
    %% AUCTION
    %% ========================
    class Auction {
        -int id
        -int productId
        -String productName
        -String category
        -int sellerId
        -String sellerName
        -double startingPrice
        -double currentPrice
        -double minBidIncrement
        -double buyNowPrice
        -LocalDateTime startTime
        -LocalDateTime endTime
        -String status
        -int bidCount
        -Integer winnerId
        -String winnerName
        +isActive() boolean
        +getCategoryEmoji() String
    }

    %% ========================
    %% BID
    %% ========================
    class Bid {
        -int id
        -int auctionId
        -int bidderId
        -String bidderName
        -double amount
        -LocalDateTime bidTime
        -boolean isWinning
    }

    %% ========================
    %% SERVICES (LOGIC LAYER)
    %% ========================
    class UserService {
        +login(email, password, role) User
        +register(...) boolean
        -mapUser(ResultSet rs) User
    }

    class ProductService {
        +getAllProducts() List~Product~
        -mapProduct(ResultSet rs) Product
    }

    class AuctionService {
        +getAllAuctions() List~Auction~
        -mapAuction(ResultSet rs) Auction
    }

    class BidService {
        +placeBid(auctionId, bidderId, amount) boolean
    }

    class SessionService {
        <<Singleton>>
        -static User currentUser
        +setCurrentUser(User u)
        +getCurrentUser() User
        +logout()
    }

    %% ========================
    %% VIEW (FRONTEND)
    %% ========================
    class ViewFactory {
        <<Singleton>>
        +getInstance() ViewFactory
        +showLogin()
        +showAdmin()
        +showClient()
    }

    class LoginController {
        +initialize()
        +handleLogin()
        +handleRegister()
    }

    %% ========================
    %% INHERITANCE
    %% ========================
    Entity <|-- User
    Entity <|-- Product
    Entity <|-- Auction
    Entity <|-- Bid

    User <|-- Admin
    User <|-- Seller
    User <|-- Bidder

    %% ========================
    %% RELATIONSHIPS
    %% ========================
    User --> Role
    User --> Status

    Product --> User : sellerId
    Auction --> Product : productId
    Auction --> User : sellerId
    Auction --> User : winnerId

    Bid --> Auction : auctionId
    Bid --> User : bidderId

    %% ========================
    %% SERVICE RELATIONS
    %% ========================
    UserService --> User
    ProductService --> Product
    AuctionService --> Auction
    BidService --> Bid

    LoginController --> UserService
    LoginController --> ViewFactory
    LoginController --> SessionService
```