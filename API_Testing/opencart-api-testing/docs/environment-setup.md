# Environment Setup

## 1. Application prerequisites

1. OpenCart 4.0.2.3 running locally (Docker) and reachable at your `base_url`.
2. An **API user** exists in **System → Users → API** (default name `Default`), with **Status = Enabled**.
3. Your machine IP (or the Docker gateway IP) is listed under that API user's **IP Addresses**.
4. **Flat Rate** and **Cash On Delivery** are enabled for the store.
5. Test data exists (see the variables below): a registered customer, a product with one required option, an out-of-stock product (quantity 0), a product with Shipping = No, and coupon `QA10` (10%, percentage).
6. For API-022 / API-044: `config_stock_checkout = 0` (Stock Checkout = No).

## 2. Import into Postman

1. Import `postman/OpenCart-API-Tests.postman_collection.json`.
2. Import `postman/OpenCart-Local.postman_environment.json` and select it as the active environment.
3. Fill in `api_key` and the test-data variables below. **Do not commit the API key.**
4. Run the collection with the **Collection Runner** in the default order.

## 3. Environment variables

| Variable | Initial value | Type | Notes |
|---|---|---|---|
| `base_url` | `http://localhost:8080` | default | Base URL without a trailing slash |
| `api_username` | `Default` | default | API user name (System > Users > API) |
| `api_key` | _(empty)_ | secret | API key from the admin panel. Never commit it |
| `api_token` | _(empty)_ | default | Filled automatically by API-001 / SETUP login steps |
| `api_token_alt` | _(empty)_ | default | Second session token (SETUP steps) |
| `token_a` | _(empty)_ | default | Session A token (API-048) |
| `token_b` | _(empty)_ | default | Session B token (API-048) |
| `product_id` | `40` | default | Product without options (demo data: iPhone) |
| `product_with_option_id` | `42` | default | Product with ONE required option (create a QA product for reliable results) |
| `product_option_id` | _(empty)_ | default | product_option_id of the required option (oc_product_option) |
| `product_option_value_id` | _(empty)_ | default | product_option_value_id of a value of that option (oc_product_option_value) |
| `product_out_of_stock_id` | _(empty)_ | default | Product with quantity = 0 |
| `product_no_shipping_id` | _(empty)_ | default | Product with Shipping = No (e.g. a downloadable product) |
| `customer_id` | _(empty)_ | default | Registered customer ID (oc_customer) |
| `country_id` | `63` | default | Egypt in demo data; verify in oc_country |
| `zone_id` | _(empty)_ | default | A zone that belongs to country_id (oc_zone) |
| `uk_zone_id` | _(empty)_ | default | A zone of country 222 (United Kingdom) for API-026 |
| `coupon_code` | `QA10` | default | Valid percentage coupon (10%) |
| `coupon_expired_code` | _(empty)_ | default | Expired coupon code (API-036b); skipped when empty |
| `coupon_disabled_code` | _(empty)_ | default | Disabled coupon code (API-036c); skipped when empty |
| `voucher_theme_id` | `8` | default | Voucher theme ID (demo data) |
| `run_manual_cases` | `false` | default | Set to true to execute API-005 / API-006 after preparing their preconditions |
| `order_id` | _(empty)_ | default | Filled automatically by API-040 |
| `cart_key` | _(empty)_ | default | Filled automatically by API-014 |
| `pre_confirm_totals` | _(empty)_ | default | Filled automatically before confirm (API-050) |
| `pre_confirm_product_count` | _(empty)_ | default | Filled automatically before confirm (API-050) |

## 4. Variables that you must fill in

`api_key`, `product_option_id`, `product_option_value_id`, `product_out_of_stock_id`, `product_no_shipping_id`, `customer_id`, `zone_id`, `uk_zone_id`. Optional: `coupon_expired_code`, `coupon_disabled_code` (API-036b / 036c are skipped when empty).

Useful lookups:

```sql
SELECT customer_id, email FROM oc_customer;
SELECT product_option_id, product_id, option_id FROM oc_product_option WHERE product_id = <product_with_option_id>;
SELECT product_option_value_id, product_option_id FROM oc_product_option_value WHERE product_option_id = <product_option_id>;
SELECT zone_id, name FROM oc_zone WHERE country_id = <country_id>;
```

## 5. Manual-precondition cases

API-005 (IP not allowed) and API-006 (disabled API user) change admin settings, so they are **skipped by default**. To run them: prepare the precondition, set `run_manual_cases = true`, run only that request, then restore the setting and set the variable back to `false`.
