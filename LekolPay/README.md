# LekòlPay

An independent school-management project for Haiti. Build it in Java as you follow your backend lessons and keep your own data model and business rules.

## Start in Eclipse

1. Pull the `main` branch of `Java-Backend-Engineering`.
2. Choose **File → Import → Maven → Existing Maven Projects** and select the `LekolPay` folder, which contains its own `pom.xml`.
3. Use **JDK 25**. Open `LekolPayApplication.java`, then choose **Run As → Java Application**.
4. Open <http://localhost:8082/api/status>. You should see `{"application":"LekolPay","status":"up"}` (the field order may vary).

From a terminal in `LekolPay` with Maven and JDK 25: `mvn test` checks the endpoint and `mvn spring-boot:run` starts it. Eclipse can run the test without a separate Maven installation: right-click the test and choose **Run As → JUnit Test**.

## What to build next

Use the [32-table database diagram source](docs/lekolpay.dbml) as a map, not as a migration. This starter has no database and requires no credentials yet.

- **First lesson:** create `School` and `AcademicYear` in your own model. Add PostgreSQL, JPA, and Flyway when you reach that lesson.
- **Enrollment:** add students, classes, enrollments, and guardian links.
- **Tuition:** record a partial payment, print a receipt, and calculate the balance.
- **Later:** attendance, grades, report cards, staff roles, parent access, and notices.

Run locally with fictional data. This is a starter, not a production school system.
