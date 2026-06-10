# Migration Guide

1. Back up each Oracle legacy table (`textile`, `gfashion`, `aktextile`) to CSV.
2. Create one customer order per legacy bill. Map party name to `customer_name`, bill number to `order_number`, receipt date to creation metadata, and amount to `total_amount`.
3. Map opened/closed product status to `CONFIRMED` or `COMPLETED`. Preserve cheque, bank, and payment details in `notes` until a dedicated receivables module is introduced.
4. Import through a controlled SQL staging table or the authenticated `/api/orders` endpoint. Do not connect the new application to the Oracle `SYSTEM` schema.
5. Reconcile row counts and monetary totals for each source company.
6. Run both systems read-only for one reporting cycle, then archive the Oracle export and remove legacy credentials.

The original application is retained under `legacy/` and is not part of the Maven build.
