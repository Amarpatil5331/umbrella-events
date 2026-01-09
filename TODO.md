# TODO: Align /api/purchase/get-stock-by-product-name with /api/reports/get-product-stocks-with-product

## Task Overview
- Update the filtering logic in `PurchaseController.getStockByProductName` to filter on `group.getProductName()` instead of `stock.getProductName()`.
- This ensures the response matches the grouping logic of the reports endpoint.

## Steps
- [ ] Modify the filter in `getStockByProductName` method to use `group.getProductName().equalsIgnoreCase(productName)`
- [ ] Test the change to ensure it works as expected
