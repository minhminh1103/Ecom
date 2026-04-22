# Sơ đồ lớp UML - Hệ thống Đấu giá Trực tuyến

```mermaid
classDiagram
    %% Lớp cơ sở
    class Entity {
        <<abstract>>
        -String id
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
        +getId() String
        +getCreatedAt() LocalDateTime
        +getUpdatedAt() LocalDateTime
    }

    %% User và phân cấp
    class User {
        <<abstract>>
        -String username
        -String email
        -String passwordHash
        -Role role
        -boolean active
        +checkPassword(raw) boolean
        +changePassword(old, new) void
        +printInfo()* void
    }

    class Admin {
        -List~String~ permissions
        +grantPermission(perm) void
        +printInfo() void
    }

    class Seller {
        -List~Item~ itemsForSale
        +addItem(item) void
        +printInfo() void
    }

    class Bidder {
        -double balance
        -double maxAutoBid
        -double autoBidIncrement
        -List~String~ bidHistory
        -List~String~ watchlist
        +addFunds(amount) void
        +printInfo() void
    }

    %% Enum
    class Role {
        <<enumeration>>
        BIDDER
        SELLER
        ADMIN
    }

    class Status {
        <<enumeration>>
        ACTIVE
        BANNED
        PENDING
    }

    %% Item và phân cấp
    class Item {
        <<abstract>>
        -String name
        -String description
        -double startingPrice
        -double currentPrice
        -String sellerId
        -ItemStatus status
        +updatePrice(newPrice) void
        +getCategory()* String
    }

    class Electronics {
        -String brand
        -String model
        -int warrantyMonths
        +getCategory() String
    }

    class Art {
        -String artist
        -int year
        -String medium
        +getCategory() String
    }

    class Vehicle {
        -String manufacturer
        -String model
        -int mileage
        -int year
        +getCategory() String
    }

    class ItemStatus {
        <<enumeration>>
        DRAFT
        LISTED
        SOLD
        REMOVED
    }

    %% Auction và Bid
    class Auction {
        -String itemId
        -LocalDateTime startTime
        -LocalDateTime endTime
        -double currentPrice
        -double startingPrice
        -double minBidIncrement
        -double buyNowPrice
        -int bidCount
        -String winnerId
        -AuctionStatus status
        -int extensionTriggerSeconds
        -int extensionDurationSeconds
        +placeBid(bidderId, amount) boolean
        +extendIfNeeded() boolean
        +close() void
    }

    class AuctionStatus {
        <<enumeration>>
        PENDING
        RUNNING
        FINISHED
        CANCELED
        PAID
    }

    class Bid {
        -String auctionId
        -String bidderId
        -double amount
        -LocalDateTime timestamp
        -boolean isAutoBid
        +isHigherThan(other) boolean
    }

    %% Quan hệ kế thừa
    Entity <|-- User
    Entity <|-- Item
    Entity <|-- Auction
    Entity <|-- Bid

    User <|-- Admin
    User <|-- Seller
    User <|-- Bidder

    Item <|-- Electronics
    Item <|-- Art
    Item <|-- Vehicle

    %% Quan hệ liên kết
    User --> Role
    User --> Status
    Item --> ItemStatus
    Auction --> AuctionStatus

    Seller "1" --> "*" Item : owns
    Auction "1" --> "1" Item : for
    Auction "1" --> "*" Bid : has
    Bidder "1" --> "*" Bid : places
```