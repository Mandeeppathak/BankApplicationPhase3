# Banking Application - Phase 3 (Hibernate + MySQL)

## Setup Instructions
1. Install and start MySQL.
2. Run the following commands:
   ```sql
   CREATE DATABASE banking_app;
   CREATE USER 'bank_user'@'localhost' IDENTIFIED BY 'password';
   GRANT ALL PRIVILEGES ON banking_app.* TO 'bank_user'@'localhost';
   FLUSH PRIVILEGES;
   ```
3. Open project in IntelliJ or Eclipse.
4. Run `mvn install` to download dependencies.
5. Execute `Main.java`.

Hibernate will automatically create tables and manage transactions.
