# Acme Storefront

A small legacy-style Java web shop (servlets, JSP, JDBC). It is a sample for trying out multi-repository migrations together with **acme-billing**.

| Page | Address |
|---|---|
| Home | `/storefront/home` |
| Products | `/storefront/products` |
| Cart and checkout | `/storefront/cart` |
| Orders | `/storefront/orders` |

## How it depends on acme-billing

- **Java classes:** `OrderService` calls `InvoiceService`, and `CartServlet` uses `TaxCalculator`.
- **Database:** `OrderDao` reads billing's `invoices` table.
- **Links:** the Orders page opens invoices in the billing application.

## Run

Needs Java 8 to 17 and Maven. First run `mvn install` in acme-billing, then here:

```bash
mvn package jetty:run
```

Open http://localhost:8181/storefront. To pay invoices, also run acme-billing (port 8182). Start one application, wait until it is up, then start the other: they open the same database file.

Data is kept in an H2 database at `~/.acme-demo`, shared with acme-billing. Delete that folder to start over.
