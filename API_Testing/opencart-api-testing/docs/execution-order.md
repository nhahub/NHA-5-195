# Execution Order

The collection is designed to be run **top to bottom**. OpenCart keeps state in the API session (customer, cart, addresses, methods), so some requests open a fresh session first. Requests named `SETUP-*` are not test cases; they prepare state.

| Folder | Session | Notes |
|---|---|---|
| 1. Authentication & Session | none | API-001 saves `api_token`. API-005 / API-006 are skipped unless `run_manual_cases = true`. |
| 2. Customer | session from API-001 | API-009 needs `customer_id`. |
| 3. Cart | same session | Runs in the original order. `cart_key` comes from API-014. |
| 4. Payment & Shipping Address | **new session** (SETUP-4.1) | API-028 uses a separate session (`api_token_alt`) with a non-shipping product. |
| 5. Shipping & Payment Methods | session from folder 4 | API-030 uses a separate session (`api_token_alt`) that has no shipping address. |
| 6. Coupon, Voucher & Reward | session from folder 4 | Continues with the same cart. |
| 7. Order Confirm, Load & Comment | **new session** (SETUP-7.01) | The session is built step by step so that the negative confirm cases come first and the happy path last (see below). API-044 uses `api_token_alt`. |
| 8. Security, Robustness & Data Integrity | session from folder 7 | API-048 uses two new sessions (`token_a`, `token_b`). |

## Folder 7 sequence

Because the order cases build on each other, they are executed in this order (not in ID order):

1. `API-041` – confirm with an empty session → missing product / customer / payment errors
2. Setup customer, cart, payment address → `API-042` – missing shipping errors
3. Setup shipping address, quotes, save method → `API-043` – missing payment method
4. Setup payment methods, save `cod.cod`, apply coupon → `API-045a` – comment missing
5. Cart snapshot (for API-050) → `API-045b` – comment saved
6. `API-040` – **happy path**, saves `order_id`
7. `API-046a` / `API-046b` – load the order / non-existent order
8. New session → out-of-stock product → `API-044`

## Cases split into several requests

| Case | Requests |
|---|---|
| API-012 | 012a (customer_id=999999), 012b (customer_group_id=999) |
| API-018 | 018a (quantity 0), 018b (-3), 018c (abc) |
| API-032 | 032a (ups.ground), 032b (flat), 032c (field missing) |
| API-034 | 034a (cod.cod), 034b (paypal.paypal) |
| API-036 | 036a (NOPE999), 036b (expired), 036c (disabled) |
| API-038 | 038a (valid), 038b (invalid amount / email) |
| API-039 | 039a (available), 039b (maximum), 039c (reward=999999) |
| API-045 | 045a (comment missing), 045b (comment saved) |
| API-046 | 046a (existing order), 046b (non-existent order) |

## API-049 (response contract)

Implemented as a **collection-level test script**. It runs after every request and checks: `Content-Type: application/json`, valid JSON (no PHP Warning/Notice HTML) and response time below 2000 ms. API-007 and API-008 are exempt because the permission-denied response may be HTML.

## API-050 (consistency)

The automated part compares the cart response after `order.load` with the snapshot taken before confirm. The comparison with `oc_order_total` (DB-056) and with the order page in the admin panel is manual.
