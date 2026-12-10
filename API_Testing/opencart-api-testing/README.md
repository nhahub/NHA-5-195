# OpenCart 4.0.2.3 – API Testing

![Test cases](https://img.shields.io/badge/test%20cases-50-blue) ![Tool](https://img.shields.io/badge/Postman-Newman-orange) ![Application](https://img.shields.io/badge/OpenCart-4.0.2.3-green) ![Status](https://img.shields.io/badge/cycle-1-lightgrey)

API test suite for the OpenCart **Storefront API** (`index.php?route=api/...`), the same API the admin panel uses in *Sales → Orders → Add / Edit*. It verifies that the whole order-creation flow works through the API, that validation, session and authorization are sound, and that API actions are reflected correctly in the database and in the admin panel.

## Scope

| Group | Case IDs | Cases |
|---|---|---|
| Authentication & Session | `API-001` → `API-008` | 8 |
| Customer | `API-009` → `API-012` | 4 |
| Cart | `API-013` → `API-022` | 10 |
| Payment & Shipping Address | `API-023` → `API-028` | 6 |
| Shipping & Payment Methods | `API-029` → `API-034` | 6 |
| Coupon, Voucher & Reward | `API-035` → `API-039` | 5 |
| Order Confirm, Load & Comment | `API-040` → `API-046` | 7 |
| Security, Robustness & Data Integrity | `API-047` → `API-050` | 4 |
| **Total** | `API-001` → `API-050` | **50** |

## Important facts (read first)

1. Login uses `username` + `key` and requires the client IP in the API user's IP list.
2. After login, every request needs `api_token` as a **URL parameter** (not a header or cookie).
3. **Every endpoint returns HTTP 200**, even on failure. Assertions are on the `success` / `error` JSON keys.
4. The session keeps customer, addresses and methods: request order is mandatory (quotes before `.save`).
5. Method codes use `extension.code`, e.g. `flat.flat`, `cod.cod`.

Details: [`docs/key-facts.md`](docs/key-facts.md).

## Repository structure

```
opencart-api-testing/
├── README.md
├── postman/
│   ├── OpenCart-API-Tests.postman_collection.json   # 84 requests (62 tests + 22 setup)
│   └── OpenCart-Local.postman_environment.json      # variables (api_key is empty and marked secret)
├── docs/
│   ├── test-plan.md
│   ├── test-cases.md            # all 50 cases with expected results
│   ├── key-facts.md
│   ├── environment-setup.md     # prerequisites + every variable explained
│   ├── execution-order.md       # sessions, run order, split cases
│   └── running-with-newman.md
├── results/
│   ├── execution-report.xlsx    # tracking sheet with summary dashboard
│   ├── api-test-cases.csv       # same data as plain text (diff-friendly)
│   └── newman-reports/          # generated reports (git-ignored)
└── bugs/
    └── BUG-TEMPLATE.md
```

## Quick start

1. Prepare OpenCart and add your IP to **System → Users → API → IP Addresses** ([setup guide](docs/environment-setup.md)).
2. Import the collection and the environment into Postman and select the environment.
3. Fill in `api_key` and the test-data variables (customer, products, zones, coupons).
4. Run the collection with the **Collection Runner** in the default order, or use Newman ([guide](docs/running-with-newman.md)).
5. Record results in `results/execution-report.xlsx`; create a `bugs/BUG-xxx.md` for every failure.

```bash
newman run postman/OpenCart-API-Tests.postman_collection.json \
  -e postman/OpenCart-Local.postman_environment.json \
  --env-var "api_key=<YOUR_API_KEY>" --env-var "customer_id=<ID>"
```

## How the collection works

- **Assertions** are written for every case in the request's *Tests* tab and check the `success` / `error` keys, messages, and structure.
- **Variables** such as `api_token`, `cart_key` and `order_id` are filled automatically by earlier requests.
- **API-049** (response contract: JSON, no PHP warnings, < 2000 ms) is a collection-level script that runs after every request.
- **Manual-precondition cases** (API-005, API-006) are skipped unless `run_manual_cases = true`.
- Requests named `SETUP-*` prepare session state and are not test cases.

## Linked test phases

| Phase | Link |
|---|---|
| Database tests | DB-053 → DB-060 (order, totals, stock), DB-041, DB-043, DB-045 (cart) |
| Admin tests | TC-AD-123 → TC-AD-137 |

See the *Linked TC / DB* column in [`docs/test-cases.md`](docs/test-cases.md).

## Execution status

| Group | Total | Pass | Fail | Observation | Not executed |
|---|---|---|---|---|---|
| Authentication & Session | 8 | 0 | 0 | 0 | 8 |
| Customer | 4 | 0 | 0 | 0 | 4 |
| Cart | 10 | 0 | 0 | 0 | 10 |
| Payment & Shipping Address | 6 | 0 | 0 | 0 | 6 |
| Shipping & Payment Methods | 6 | 0 | 0 | 0 | 6 |
| Coupon, Voucher & Reward | 5 | 0 | 0 | 0 | 5 |
| Order Confirm, Load & Comment | 7 | 0 | 0 | 0 | 7 |
| Security, Robustness & Data Integrity | 4 | 0 | 0 | 0 | 4 |
| **Total** | **50** | 0 | 0 | 0 | **50** |

_Update after each run (the live version is the *Summary* sheet in the execution report)._

## Security note

The API key is **never** stored in this repository. The environment file ships with an empty, secret `api_key`; pass it locally or with `--env-var`.
