# Key Facts About the OpenCart 4.0.2.3 API

Five facts from the OpenCart 4.0.2.3 code base that shape how the requests are written and how results are judged.

| # | Fact | Impact on the test cases |
|---|---|---|
| 1 | Login takes `username` and `key` as POST form fields, checks that the client IP is in the API user's IP list, and returns an `api_token` which is the session ID. | Add your machine IP (or the Docker gateway IP) in **System → Users → API → IP Addresses**, otherwise the login returns `error_ip`. |
| 2 | Every request after login must carry `api_token` as a **GET parameter** in the URL. The session is opened with it in `startup/session`; any route starting with `api/` without `api_id` in the session is redirected to `error/permission`. | The token is not a header or a cookie. Putting it in the body does not work. |
| 3 | Every endpoint returns **HTTP 200**, even on failure. Success or failure is shown by a `success` or `error` key in the JSON. | Assertions are on `json.success` / `json.error`, not on the status code. |
| 4 | The session stores the customer, addresses and methods. `shipping_method` (GET quotes) must be called **before** `shipping_method.save`, and the same for payment, because the save validates the code against `session.data['shipping_methods']`. | The order of requests in the collection is mandatory. |
| 5 | Shipping and payment codes use the `extension.code` format with a dot, for example `flat.flat` and `cod.cod`. | Any other format returns `error_shipping_method` / `error_payment_method`. |

## Execution assumptions

- `base_url = http://localhost:8080` (change it to your Docker port).
- Flat Rate and Cash On Delivery are enabled in the store.
- `config_checkout_payment_address = 1`.
- All cases run with `language=en-gb&store_id=0`.
- Guest Checkout setting is not required for the API.

## Official API surface (controllers)

`api/account/login`, `api/sale/customer`, `api/sale/cart`, `api/sale/payment_address`, `api/sale/shipping_address`, `api/sale/shipping_method`, `api/sale/payment_method`, `api/sale/coupon`, `api/sale/voucher`, `api/sale/reward`, `api/sale/affiliate`, `api/sale/order`.

This is the Storefront API that the admin panel itself uses in **Sales → Orders → Add / Edit**.

## Relation to the other test phases

Each Confirm case has a matching database case (DB-053 → DB-060) and an admin-panel case (TC-AD-123 → TC-AD-137). The *Linked TC / DB* column of every case shows the exact links.
