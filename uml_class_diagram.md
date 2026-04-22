# Sơ đồ lớp UML (UML Class Diagram)

Dưới đây là sơ đồ lớp UML cho phần `Models` của project eCom. Sơ đồ này mô tả các thực thể chính, thuộc tính và mối quan hệ giữa chúng (kế thừa, liên kết).

```mermaid
classDiagram
    %% Abstract Base Classes
    class Entity {
        <<abstract>>
        -int id
        +int getId()
        +void setId(int id)
    }

    class User {
        <<abstract>>
        -String name
        -String email
        -String passwordHash
        -Role role
        -Status status
        -String createdAt
        +boolean isActive()
        +String toString()
    }

    %% Concrete User Classes
    class Admin {
        +Admin()
        +Admin(int id, String name, String email, Status status)
    }

    class Seller {
        +Seller()
        +Seller(int id, String name, String email, Status status)
    }

    class Bidder {
        +Bidder()
        +Bidder(int id, String name, String email, Status status)
    }

    %% Enums
    class Role {
        <<enumeration>>
        ADMIN
        SELLER
        BIDDER
        +Role fromString(String value)$
    }

    class Status {
        <<enumeration>>
        ACTIVE
        BANNED
        +Status fromString(String value)$
    }

    %% Domain Models
    class Bid {
        -int auctionId
        -String productName
        -int bidderId
        -String bidderName
        -double amount
        -LocalDateTime bidTime
        -boolean isWinning
        +Bid()
        +Bid(int auctionId, int bidderId, double amount)
    }

    class Product {
        -int id
        -String name
        -String description
        -String category
        -String condition
        -String imagePath
        -int sellerId
        -String sellerName
        +Product()
        +Product(int id, String name, String category, String condition, int sellerId)
        +String getCategoryEmoji()
    }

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
        +Auction()
        +boolean isActive()
        +String getCategoryEmoji()
    }

    %% Relationships
    Entity <|-- User
    Entity <|-- Bid
    User <|-- Admin
    User <|-- Seller
    User <|-- Bidder

    User --> Role : role
    User --> Status : status

    %% Note for logical links
    note for Bid "Liên kết logic với Auction (auctionId) và Bidder (bidderId)"
    note for Product "Liên kết logic với Seller (sellerId)"
    note for Auction "Liên kết logic với Product (productId) và Seller (sellerId)"
```
