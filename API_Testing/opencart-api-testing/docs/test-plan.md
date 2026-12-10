# API Test Plan

## 1. Objective
Verify that the complete order-creation flow works through the OpenCart Storefront API, that validation, session and authorization are correct, and that what is done through the API is correctly reflected in the database and in the admin panel.

## 2. Environment

| Item | Value |
|---|---|
| Application | OpenCart 4.0.2.3 (Docker, local) |
| API | Storefront API, `index.php?route=api/...` |
| Tools | Postman + Newman |
| Case prefix | `API-xxx` |
| Cycle | Cycle 1 |
| Author | QA Testing Team |

## 3. Scope

| Group | Case IDs | Cases |
|---|---|---|
| Authentication & Session | API-001 → API-008 | 8 |
| Customer | API-009 → API-012 | 4 |
| Cart | API-013 → API-022 | 10 |
| Payment & Shipping Address | API-023 → API-028 | 6 |
| Shipping & Payment Methods | API-029 → API-034 | 6 |
| Coupon, Voucher & Reward | API-035 → API-039 | 5 |
| Order Confirm, Load & Comment | API-040 → API-046 | 7 |
| Security, Robustness & Data Integrity | API-047 → API-050 | 4 |
| **Total** | API-001 → API-050 | **50** |

Priorities: High 38, Medium 11, Low 1.

## 4. Approach
- One Postman collection, one folder per group, executed top to bottom ([execution order](execution-order.md)).
- Assertions on the `success` / `error` JSON keys (all endpoints return HTTP 200).
- Collection-level script enforces the response contract (JSON, no PHP warnings, < 2000 ms) for every request.
- Tokens, IDs and snapshots are passed between requests through environment variables.
- Cases that change admin settings (API-005, API-006) are manual-precondition cases and are skipped by default.
- Database and admin-panel verification points are listed in the *Validation Points* column and are linked to the DB cases (DB-053 → DB-060).

## 5. Automation coverage

| Automation level | Cases |
|---|---|
| Automated + manual DB/Admin check | API-001, API-002, API-013, API-019, API-021, API-027, API-040, API-045, API-047, API-050 |
| Automated | API-003, API-004, API-007, API-008, API-010, API-011, API-012, API-014, API-015, API-018, API-020, API-024, API-029, API-031, API-032, API-033, API-034, API-037, API-039, API-041, API-042, API-043, API-046, API-048 |
| Manual precondition | API-005, API-006 |
| Automated (needs setup data) | API-009, API-016, API-017, API-022, API-023, API-025, API-026, API-028, API-030, API-035, API-036, API-038, API-044 |
| Collection-level | API-049 |

## 6. Collection statistics

- Postman requests: **84** (62 test requests + 22 setup requests)
- Test requests cover 49 cases directly; API-049 is a collection-level script.

## 7. Risks and observations
- API-018: quantity 0 / negative / non-numeric — a line with quantity ≤ 0 or a negative total is a **High** defect.
- API-020: no validation of a non-existent cart key — log as an **Observation (Low)**.
- API-039: in an API session the customer is not logged in, so reward points are usually 0 — record the actual behaviour.
- Cases depending on store configuration (API-022, API-044) need `config_stock_checkout = 0`.
