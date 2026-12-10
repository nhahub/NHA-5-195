# Running with Newman (CLI)

```bash
npm install -g newman newman-reporter-htmlextra

newman run postman/OpenCart-API-Tests.postman_collection.json \
  -e postman/OpenCart-Local.postman_environment.json \
  --env-var "api_key=<YOUR_API_KEY>" \
  --env-var "customer_id=<ID>" \
  --delay-request 200 \
  -r cli,htmlextra \
  --reporter-htmlextra-export results/newman-reports/report.html
```

- Pass secrets with `--env-var`; do not write them into the environment file.
- `--delay-request 200` avoids hammering a local Docker instance.
- Add `--folder "3. Cart"` to run a single folder (folders after the first depend on session state, so run `1. Authentication & Session` first when you do this).
- HTML and JSON reports go to `results/newman-reports/` (ignored by git).
