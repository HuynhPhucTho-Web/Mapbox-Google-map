# Mapbox-Google-map

A Java web application (Jakarta EE / JSP / Servlet) that lets users pick **pickup** and **delivery** addresses using Mapbox Geocoder, calculates driving routes via the **Mapbox Directions API**, and manages delivery orders backed by SQL Server.

## ✨ Features

- Interactive map powered by **Mapbox GL JS v2.15.0** with driving route rendering (**Mapbox Directions Plugin**).
- Address autocomplete search for pickup and delivery points (**Mapbox Geocoder**).
- Backend proxy endpoint (`GET /route`) calling the **Mapbox Directions API v5** and returning GeoJSON route data.
- Order & location models (`Order`, `PickupLocation`, `DeliveryLocation`) with SQL Server DAO layer (`OrderDAO`).

## 📁 Project Structure

```text
Mapbox-Google-map/
└── GoogleMap/
    ├── pom.xml                                              # Maven configuration & dependencies
    ├── nb-configuration.xml                                 # NetBeans IDE configuration
    ├── nbactions.xml                                        # NetBeans Maven actions
    └── src/main/
        ├── java/
        │   ├── controller/
        │   │   ├── AddOrderServlet.java                     # GET/POST /add-order
        │   │   ├── OrderServlet.java                        # GET /orders?id=<orderId>
        │   │   └── MapDirectionServlet.java                 # GET /route (Directions API JSON proxy)
        │   ├── dao/
        │   │   └── OrderDAO.java                            # SQL Server CRUD for orders & locations
        │   ├── model/
        │   │   ├── Order.java
        │   │   ├── PickupLocation.java
        │   │   └── DeliveryLocation.java
        │   └── utils/
        │       ├── DBContext.java                           # SQL Server JDBC connection
        │       └── MapService.java                          # Mapbox Directions API client
        ├── resources/META-INF/persistence.xml
        └── webapp/
            ├── add_order.jsp                                # Create order with geocoder & live route
            ├── map.jsp                                      # Delivery route map view
            ├── orders.jsp                                   # Order list view
            ├── META-INF/context.xml                         # Context path: /GoogleMap
            └── WEB-INF/
                ├── beans.xml
                └── web.xml
```

## 🛠 Prerequisites

- **JDK:** 11 or higher
- **Maven:** 3.6+
- **Servlet Container:** Apache Tomcat **10.x** (Jakarta EE 10 / `jakarta.servlet.*`)
- **Database:** Microsoft SQL Server (for order persistence)
- **Mapbox Account:** A valid [Mapbox Access Token](https://account.mapbox.com/access-tokens/)
- **IDE (optional):** Apache NetBeans / IntelliJ IDEA / Eclipse

> ⚠️ **Note:** This project uses `jakarta.servlet.*`, so it will **not** run on Tomcat 9 or older (which use `javax.servlet.*`).

## ⚙️ Setup & Configuration

### 1. Configure Your Mapbox Access Token

Create a public access token in your [Mapbox Dashboard](https://account.mapbox.com/access-tokens/) and update it in the following files:

- **Backend:** [`GoogleMap/src/main/java/utils/MapService.java`](GoogleMap/src/main/java/utils/MapService.java)
  ```java
  private static final String MAPBOX_TOKEN = "YOUR_MAPBOX_TOKEN";
  ```
- **Frontend:**
  - [`GoogleMap/src/main/webapp/add_order.jsp`](GoogleMap/src/main/webapp/add_order.jsp) — replace `mapboxgl.accessToken`
  - [`GoogleMap/src/main/webapp/map.jsp`](GoogleMap/src/main/webapp/map.jsp) — replace `mapboxgl.accessToken`

### 2. Configure SQL Server Database

1. Create a database named `Map` in SQL Server and create the tables expected by [`OrderDAO.java`](GoogleMap/src/main/java/dao/OrderDAO.java):

   ```sql
   CREATE DATABASE Map;
   GO
   USE Map;
   GO

   CREATE TABLE pickup_locations (
       pickup_id INT IDENTITY(1,1) PRIMARY KEY,
       name NVARCHAR(255),
       address NVARCHAR(500),
       latitude FLOAT NOT NULL,
       longitude FLOAT NOT NULL
   );

   CREATE TABLE delivery_locations (
       delivery_id INT IDENTITY(1,1) PRIMARY KEY,
       recipient_name NVARCHAR(255),
       address NVARCHAR(500),
       latitude FLOAT NOT NULL,
       longitude FLOAT NOT NULL
   );

   CREATE TABLE orders (
       order_id INT IDENTITY(1,1) PRIMARY KEY,
       pickup_id INT NOT NULL FOREIGN KEY REFERENCES pickup_locations(pickup_id),
       delivery_id INT NOT NULL FOREIGN KEY REFERENCES delivery_locations(delivery_id)
   );
   ```

2. Update your SQL Server connection details in [`GoogleMap/src/main/java/utils/DBContext.java`](GoogleMap/src/main/java/utils/DBContext.java):

   ```java
   String dbURL = "jdbc:sqlserver://localhost:1433;"
           + "databaseName=Map;"
           + "user=sa;"
           + "password=YOUR_PASSWORD;"
           + "encrypt=true;trustServerCertificate=true;";
   ```

3. Ensure the SQL Server JDBC driver (`mssql-jdbc`) is available in `pom.xml` or your Tomcat `lib/` folder when running against SQL Server.

## 🚀 Build & Run

### Option 1: Maven + Apache Tomcat 10

1. **Clone the repository:**
   ```bash
   git clone https://github.com/HuynhPhucTho-Web/Mapbox-Google-map.git
   cd Mapbox-Google-map/GoogleMap
   ```

2. **Build the WAR file:**
   ```bash
   mvn clean package
   ```
   The output archive will be created at `GoogleMap/target/GoogleMap-1.0-SNAPSHOT.war`.

3. **Deploy to Tomcat 10:**
   - Copy `GoogleMap-1.0-SNAPSHOT.war` into `<TOMCAT_HOME>/webapps/` (optionally rename it to `GoogleMap.war` for a shorter URL).
   - Start Tomcat 10 (`bin/startup.bat` on Windows or `bin/startup.sh` on macOS/Linux).

### Option 2: Apache NetBeans IDE

1. Open NetBeans → **File** → **Open Project** → select `Mapbox-Google-map/GoogleMap`.
2. Make sure **Apache Tomcat 10** is configured under **Services** → **Servers**.
3. Right-click the **GoogleMap** project → click **Run**.

## 🗺 Endpoints & Usage

Assuming the app is deployed at `http://localhost:8080/GoogleMap`:

| Endpoint | Method | Description |
| --- | --- | --- |
| `/add-order` | `GET` | Opens `add_order.jsp` to search pickup & delivery addresses and preview the route on Mapbox. |
| `/add-order` | `POST` | Form submission endpoint (stub in `AddOrderServlet.doPost` — wire to `OrderDAO.insertNewOrder(...)` to persist orders). |
| `/orders?id=<orderId>` | `GET` | Loads the specified order from SQL Server and forwards pickup/delivery coordinates to `map.jsp`. |
| `/route?startLat=...&startLng=...&endLat=...&endLng=...` | `GET` | Calls Mapbox Directions API v5 and returns the driving route as GeoJSON. |

Example `/route` request:

```text
http://localhost:8080/GoogleMap/route?startLat=21.028511&startLng=105.804817&endLat=21.030653&endLng=105.847130
```

## 📝 Notes & Known Limitations

- **Tokens & Credentials:** Avoid committing real Mapbox tokens or SQL Server passwords in source files — move them to environment variables or external configuration before deploying to production.
- **Work-in-progress items:**
  - `AddOrderServlet.doPost` is currently a stub ready to be connected to `OrderDAO.insertNewOrder(...)`.
  - `map.jsp` currently uses sample coordinates centered on Hanoi; update the script to read the forwarded `pickupLat`, `pickupLng`, `deliveryLat`, and `deliveryLng` request attributes from `OrderServlet`.
  - `orders.jsp` uses JSTL `<c:forEach>` and links to `order-map?id=...`, while `OrderServlet` is mapped to `/orders`.
