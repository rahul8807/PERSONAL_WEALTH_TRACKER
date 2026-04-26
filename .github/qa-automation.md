# QA Automation Assets

This repository includes a dedicated workflow at `.github/workflows/qa-automation.yml`.

## Expected files
- `qa/postman/finance-tracker.postman_collection.json` (required)
- `qa/postman/finance-tracker.postman_environment.json` (optional)

## Runtime variable
- Set repository variable `QA_BASE_URL` to the target API endpoint for scheduled runs.
- You can override it in manual workflow dispatch input `target_base_url`.

## Manual run
Use GitHub Actions -> `QA Automation` workflow and select:
- `test_suite`: `smoke` or `regression`
- `target_base_url`: optional override

## Reports
Workflow uploads `qa-automation-reports` artifact containing Newman HTML/JSON reports.
