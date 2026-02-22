# 🎬 SAB_Filmovi – Movie Rating Database System

> A full-stack database application for managing movies, users, ratings, tags, watchlists, and genre-based reward logic — built with **Java (JDBC)** and **Microsoft SQL Server**.

**Course:** Software Architecture and Databases (SAB)  
**Institution:** University of Belgrade – School of Electrical Engineering (ETF)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Database Schema](#database-schema)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
- [Build & Run](#build--run)
- [Project Structure](#project-structure)
- [T-SQL Components](#t-sql-components)
- [Testing](#testing)
- [License](#license)

---

## Overview

**SAB_Filmovi** is a relational database project that models a simplified movie platform (similar to IMDb/Letterboxd). Users can rate movies, tag them, maintain personal watchlists, and earn rewards based on genre preferences and rating behavior.

The application layer is implemented in **Java** using raw **JDBC** (no ORM), and all business-critical logic is enforced at the database level through **stored procedures** and **triggers**.

---

## Architecture

```
┌─────────────────────────────────────────────────┐
│                  Java Application                │
│  ┌───────────┐  ┌───────────┐  ┌──────────────┐ │
│  │   Users    │  │  Movies   │  │   Ratings    │ │
│  │ Operations │  │ Operations│  │  Operations  │ │
│  └─────┬─────┘  └─────┬─────┘  └──────┬───────┘ │
│  ┌─────┴─────┐  ┌─────┴─────┐  ┌──────┴───────┐ │
│  │   Genres   │  │   Tags    │  │  Watchlists  │ │
│  │ Operations │  │ Operations│  │  Operations  │ │
│  └─────┬─────┘  └─────┬─────┘  └──────┬───────┘ │
│        └──────────┬────┴───────────────┘         │
│            ┌──────┴──────┐                       │
│            │  DB.java    │  (Singleton JDBC)     │
│            └──────┬──────┘                       │
└───────────────────┼─────────────────────────────┘
                    │  JDBC
┌───────────────────┼─────────────────────────────┐
│           Microsoft SQL Server                   │
│   ┌───────────────┴────────────────────┐        │
│   │        SAB_Filmovi Database        │        │
│   │  ● Tables   ● Triggers            │        │
│   │  ● Indexes  ● Stored Procedures   │        │
│   └────────────────────────────────────┘        │
└─────────────────────────────────────────────────┘
```

---

## Database Schema

```
Users ──────────┐
  UserId (PK)   │
  Username (UQ) │       Ratings
  RewardCount   ├──────── UserId  (PK, FK)
                │         MovieId (PK, FK)
Movies ─────────┤         Score
  MovieId (PK)  │         RatedAt
  Title         │
  Director      ├──── Watchlist
                │       UserId  (PK, FK)
Genres ─────────┤       MovieId (PK, FK)
  GenreId (PK)  │
  Name (UQ)     ├──── MovieGenre
                │       MovieId (PK, FK)
Tags ───────────┤       GenreId (PK, FK)
  TagId (PK)    │
  Name (UQ)     ├──── MovieTag
                │       MovieId (PK, FK)
UserRewardLog ──┘       TagId   (PK, FK)
  UserId  (PK, FK)
  MovieId (PK, FK)
  GrantedAt
  AvgAtGrant
```

---

## Features

| Module | Capabilities |
|--------|-------------|
| **Users** | Create users, query user info, manage reward counts |
| **Movies** | Add/remove movies, associate directors, multi-genre support |
| **Genres** | CRUD operations, unique genre constraint |
| **Tags** | Tag movies with user-defined labels, M:N relationships |
| **Ratings** | Score movies (1–10), track rating timestamps |
| **Watchlists** | Personal per-user movie watchlists |
| **Rewards** | Automatic reward logic via stored procedure (`SP_REWARD_USER_AWARD`) |
| **Validation** | Trigger-based blocking of extreme rating patterns (`TR_BLOCK_EXTREME_RATINGS`) |

---

## Prerequisites

| Tool | Version | Notes |
|------|---------|-------|
| **Java JDK** | 11+ | `JAVA_HOME` must be set |
| **Microsoft SQL Server** | 2019+ (or Express) | LocalDB or full instance |
| **MSSQL JDBC Driver** | 13.2.0 | Place in `lib/` directory |
| **JUnit 4** | 4.13.2 | Place in `lib/` directory |
| **GNU Make** *(optional)* | 4.x | For Makefile-based builds |

---

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/SAB_Filmovi.git
cd SAB_Filmovi
```

### 2. Create the database

Open **SQL Server Management Studio** (SSMS) or **Azure Data Studio** and execute:

```sql
-- Option A: Run the schema script
-- Open and execute ml210070.sql

-- Option B: Restore from backup
RESTORE DATABASE SAB_Filmovi FROM DISK = '<full-path-to>/ml210070.bak'
```

### 3. Deploy T-SQL objects

Execute `ml210070-tsql.sql` to create stored procedures and triggers:

- `SP_REWARD_USER_AWARD` — Reward logic for loyal genre fans
- `TR_BLOCK_EXTREME_RATINGS` — Prevents suspicious extreme rating patterns

### 4. Configure database connection

Edit `src/rs/ac/bg/etf/sab/student/DB.java` and update:

```java
private static final String username = "sa";
private static final String password = "YOUR_PASSWORD";
private static final String database = "SAB_Filmovi";
private static final int    port     = 1433;
private static final String server   = "localhost";
```

### 5. Add dependencies

Create a `lib/` directory and place the following JARs:

```
lib/
├── mssql-jdbc-13.2.0.jre11.jar
├── junit-4.13.2.jar
├── hamcrest-core-1.3.jar
└── SAB_projekat_2025_javni_test.jar
```

---

## Build & Run

### Using Make

```bash
make              # Compile all sources
make run           # Compile & run test suite via StudentMain
make test          # Compile & run JUnit public tests
make clean         # Remove compiled artifacts
make help          # Show all available targets
```

### Manual compilation

```bash
# Compile
javac -encoding UTF-8 -d out -cp "src;lib/*" -sourcepath src src/rs/ac/bg/etf/sab/**/*.java

# Run main
java -cp "out;lib/*" rs.ac.bg.etf.sab.StudentMain

# Run JUnit tests
java -cp "out;lib/*" org.junit.runner.JUnitCore rs.ac.bg.etf.sab.PublicTest
```

---

## Project Structure

```
SAB_Filmovi/
│
├── Makefile                          # Build automation
├── README.md                         # This file
├── .gitignore                        # Git ignore rules
│
├── ml210070.sql                      # Full database schema (DDL + constraints + indexes)
├── ml210070-tsql.sql                 # Stored procedures & triggers
├── ml210070.bak                      # SQL Server database backup
│
├── lib/                              # External JARs (not committed)
│   ├── mssql-jdbc-13.2.0.jre11.jar
│   ├── junit-4.13.2.jar
│   ├── hamcrest-core-1.3.jar
│   └── SAB_projekat_2025_javni_test.jar
│
└── src/
    └── rs/ac/bg/etf/sab/
        ├── StudentMain.java          # Entry point — wires operations & runs tests
        ├── PublicTest.java           # JUnit test suite (public tests)
        └── student/
            ├── DB.java                        # Singleton JDBC connection manager
            ├── ml210070_GeneralOperations.java # Database reset / maintenance
            ├── ml210070_GenresOperations.java  # Genre CRUD
            ├── ml210070_MoviesOperations.java  # Movie CRUD + genre/tag linking
            ├── ml210070_RatingsOperations.java # Rating management
            ├── ml210070_TagsOperations.java    # Tag CRUD
            ├── ml210070_UsersOperations.java   # User management
            └── ml210070_WatchlistsOperations.java # Watchlist management
```

---

## T-SQL Components

### `SP_REWARD_USER_AWARD`

Awards a user a reward point when **all** of the following conditions are met:

1. The user has rated **≥ 10 distinct movies**
2. The movie belongs to at least one of the user's **favorite genres** (avg rating ≥ 8.0)
3. The movie's **global average rating** (excluding the user) is **< 6.0**
4. The reward is **idempotent** — at most one reward per (user, movie) pair

### `TR_BLOCK_EXTREME_RATINGS`

An `AFTER INSERT, UPDATE` trigger on `Ratings` that **rolls back** a rating if:

- The new score is extreme (1 or 10), **and**
- The user already has **> 3 extreme ratings** in any shared genre with **< 3 neutral ratings** (6–8)

---

## Testing

The project includes a public test suite (`PublicTest.java`) provided by the course. Tests cover:

- User creation and uniqueness
- Movie-genre associations
- Rating insertion and constraint enforcement
- Watchlist operations
- Reward logic via stored procedure
- Trigger-based rating validation

Run tests with:

```bash
make test
```

All tests use `@Before` / `@After` hooks to call `eraseAll()`, ensuring a clean database state for each test case.

---

## License

This project was developed as part of the **SAB** course at the **University of Belgrade, School of Electrical Engineering**. It is intended for educational purposes.
