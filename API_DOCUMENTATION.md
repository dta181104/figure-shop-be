# API Documentation

## Admin API

### POST /admin/create
- **Request Body:** None

### GET /admin/accounts# API Documentation

## Admin API

### POST /admin/create
- **Description:** Create a new user account.
- **Request Body:** `UserCreationRequest`
```json
{
    "code": "USER001",
    "name": "John Doe",
    "sex": true,
    "address": "123 Main St",
    "phone": "1234567890",
    "email": "john.doe@example.com",
    "status": "ACTIVE",
    "date": "1990-01-01",
    "username": "johndoe",
    "pass": "password123",
    "roles": [2]
}
```
- **Response:** `UserResponse`
```json
{
    "id": 1,
    "code": "USER001",
    "name": "John Doe",
    "sex": true,
    "address": "123 Main St",
    "phone": "1234567890",
    "email": "john.doe@example.com",
    "status": "ACTIVE",
    "date": "1990-01-01",
    "username": "johndoe",
    "avatar": null,
    "roles": [{"id": 1, "code": "USER", "name": "User", ...}]
}
```

### GET /admin/accounts
- **Description:** Get a paginated list of user accounts.
- **Query Parameters:**
  - `pageIndex` (int, optional, default: 1)
  - `pageSize` (int, optional, default: 10)
  - `keyword` (String, optional)
- **Response:** Paginated list of `UserResponse` objects.

### GET /admin/find/{code}
- **Description:** Find a user by their code.
- **Path Variable:** `code` (String)
- **Response:** `UserResponse`

### PUT /admin/update/{code}
- **Description:** Update a user's account information.
- **Path Variable:** `code` (String)
- **Request Body:** `UserUpdateRequest`
```json
{
    "name": "John Doe Updated",
    "address": "456 New St",
    "phone": "0987654321",
    "roles": [1, 2]
}
```
- **Response:** `UserResponse`

### DELETE /admin/delete/{code}
- **Description:** Delete a user account by code.
- **Path Variable:** `code` (String)
- **Response:** `UserResponse` of the deleted user.

## Authentication API

### POST /auth/token
- **Description:** Authenticate a user and get a JWT token.
- **Request Body:** `AuthenticationRequest`
```json
{
    "username": "johndoe",
    "pass": "password123"
}
```
- **Response:** `AuthenticationResponse`
```json
{
    "token": "...",
    "authenticated": true
}
```

### POST /auth/introspect
- **Description:** Validate a JWT token.
- **Request Body:** `IntrospectRequest`
```json
{
    "token": "..."
}
```
- **Response:** `IntrospectResponse`
```json
{
    "valid": true
}
```

### POST /auth/logout
- **Description:** Log out a user by invalidating the token.
- **Request Body:** `LogoutRequest`
```json
{
    "token": "..."
}
```
- **Response:** Empty response body with 200 OK status.

### POST /auth/refresh
- **Description:** Refresh a JWT token.
- **Request Body:** `RefeshRequest`
```json
{
    "token": "..."
}
```
- **Response:** `AuthenticationResponse`

### POST /auth/forgot-password
- **Description:** Initiate the password reset process.
- **Query Parameters:** `email` (String), `username` (String)
- **Response:** A message indicating the result.

### POST /auth/verify-code
- **Description:** Verify the password reset code.
- **Query Parameters:** `email` (String), `token` (String)
- **Response:** A message indicating the result.

### POST /auth/reset-password
- **Description:** Reset the user's password.
- **Query Parameters:** `email` (String), `newPassword` (String)
- **Response:** A message indicating the result.

## Bill API

### POST /bills
- **Description:** Create a new bill.
- **Request Body:** `BillCreateRequest`
```json
{
    "paymentId": 1,
    "customerId": 1,
    "feeShip": 25.0,
    "customerName": "Nguyễn Văn A",
    "phone": "0987654321",
    "email": "nguyenvana@example.com",
    "note": "Giao hàng nhanh",
    "totalMoney": 1500.0,
    "address": "123 Đường ABC, Quận 1, TP.HCM"
}
```
- **Response:** `BillResponse`

### GET /bills
- **Description:** Retrieve all bills (paginated).
- **Query Parameters:**
  - `pageIndex` (int, optional, default: 1)
  - `pageSize` (int, optional, default: 10)
- **Response:** Paginated list of `BillResponse` objects.

### GET /bills/{id}
- **Description:** Retrieve a specific bill by its ID.
- **Path Variable:** `id` (Long)
- **Response:** `BillResponse`

### GET /bills/user/{customerId}
- **Description:** Retrieve all bills for a specific customer (paginated).
- **Path Variable:** `customerId` (Long)
- **Query Parameters:**
  - `pageIndex` (int, optional, default: 1)
  - `pageSize` (int, optional, default: 10)
- **Response:** Paginated list of `BillResponse` objects.

### PUT /bills/{id}
- **Description:** Update an existing bill.
- **Path Variable:** `id` (Long)
- **Request Body:** `BillUpdateRequest`
```json
{
    "status": "Đã giao hàng",
    "customerName": "Nguyễn Văn B",
    "phone": "0912345678",
    "email": "nguyenvanb@example.com",
    "address": "456 Đường XYZ, Quận 2, TP.HCM",
    "note": "Khách đã nhận hàng"
}
```
- **Response:** `BillResponse`

### DELETE /bills/{id}
- **Description:** Soft delete a bill.
- **Path Variable:** `id` (Long)
- **Response:** Empty response body with 200 OK status.

## Brand API

### GET /brand
- **Description:** Get all brands.
- **Response:** List of `BrandResponse` objects.

### DELETE /brand/{code}
- **Description:** Delete a brand by code.
- **Path Variable:** `code` (String)
- **Response:** `BrandResponse` of the deleted brand.

### POST /brand
- **Description:** Create a new brand.
- **Request Body:** `BrandRequest`
```json
{
    "code": "BRAND01",
    "name": "Gundam",
    "status": "ACTIVE",
    "description": "A popular brand of model kits."
}
```
- **Response:** `BrandResponse`

### PUT /brand/{code}
- **Description:** Update a brand.
- **Path Variable:** `code` (String)
- **Request Body:** `BrandRequest`
- **Response:** `BrandResponse`

## CartDetail API

### POST /cart-detail
- **Description:** Add a product to the shopping cart.
- **Request Body:** `CartDetailRequest`
```json
{
    "quantity": 1,
    "productId": 1
}
```
- **Response:** `CartDetailResponse`

### DELETE /cart-detail
- **Description:** Delete products from the shopping cart.
- **Request Body:** List of product IDs (Long)
- **Response:** A message indicating the result.

## Category API

### POST /category
- **Description:** Create a new category.
- **Request Body:** `CategoryRequest`
```json
{
    "code": "CAT01",
    "name": "Model Kits",
    "status": "ACTIVE"
}
```
- **Response:** `CategoryResponse`

### GET /category
- **Description:** Get all categories.
- **Response:** List of `CategoryResponse` objects.

### DELETE /category/{code}
- **Description:** Delete a category by code.
- **Path Variable:** `code` (String)
- **Response:** Empty response body with 200 OK status.

### PUT /category/{code}
- **Description:** Update a category.
- **Path Variable:** `code` (String)
- **Request Body:** `CategoryRequest`
- **Response:** `CategoryResponse`

### GET /category/{page}
- **Description:** Get categories with pagination.
- **Path Variable:** `page` (Integer)
- **Response:** List of `CategoryResponse` objects.

### GET /category/totalPage
- **Description:** Get the total number of pages for categories.
- **Response:** A number representing the total pages.

### GET /category/find
- **Description:** Find categories by name and/or status with pagination.
- **Query Parameters:**
  - `name` (String, optional)
  - `status` (String, optional)
  - `page` (Integer)
- **Response:** List of `CategoryResponse` objects.

### GET /category/findTotalPage
- **Description:** Get the total number of pages for a category search.
- **Query Parameters:**
  - `name` (String, optional)
  - `status` (String, optional)
- **Response:** List of `CategoryResponse` objects (used to calculate total pages).

## Material API

### GET /material
- **Description:** Get all materials.
- **Response:** List of `MaterialResponse` objects.

### DELETE /material/{code}
- **Description:** Delete a material by code.
- **Path Variable:** `code` (String)
- **Response:** `MaterialResponse` of the deleted material.

### POST /material
- **Description:** Create a new material.
- **Request Body:** `MaterialRequest`
- **Response:** `MaterialResponse`

### PUT /material/{code}
- **Description:** Update a material.
- **Path Variable:** `code` (String)
- **Request Body:** `MaterialRequest`
- **Response:** `MaterialResponse`

## Momo API

### POST /momo
- **Description:** Create a Momo payment request.
- **Query Parameters:** `amount` (String), `orderInfo` (String)
- **Request Body:** `BillCreateRequest`
- **Response:** A string containing the payment URL.

### GET /momo/order-status
- **Description:** Check the status of a Momo payment.
- **Request Body:** Payment ID (String)
- **Response:** A string indicating the payment status.

## Payment API

### POST /payment/submitOrder
- **Description:** Create a VNPAY payment order.
- **Query Parameters:** `amount` (int), `orderInfo` (String)
- **Response:** A string containing the payment URL.

### GET /payment/vnpay-payment
- **Description:** Handle the VNPAY payment response.
- **Response:** A map containing payment status information.

## Permission API

### POST /permissions
- **Description:** Create a new permission.
- **Request Body:** `PermissionRequest`
- **Response:** `PermissionResponse`

### GET /permissions
- **Description:** Get all permissions.
- **Response:** List of `PermissionResponse` objects.

### DELETE /permissions/{code}
- **Description:** Delete a permission by code.
- **Path Variable:** `code` (String)
- **Response:** `PermissionResponse` of the deleted permission.

## Product API

### POST /product
- **Description:** Create a new product.
- **Request Body:** `ProductRequest`
- **Response:** `ProductResponse`

### GET /product
- **Description:** Get a paginated list of products with filtering and sorting options.
- **Query Parameters:**
  - `pageIndex` (int, optional, default: 1)
  - `pageSize` (int, optional, default: 10)
  - `keyword` (String, optional)
  - `minPrice` (BigDecimal, optional)
  - `maxPrice` (BigDecimal, optional)
  - `categoryId` (Long, optional)
  - `sortBy` (String, optional)
  - `sortDirection` (String, optional)
  - `deleted` (Boolean, optional)
- **Response:** Paginated list of `ProductResponse` objects.

### GET /product/{id}
- **Description:** Get product details by ID.
- **Path Variable:** `id` (Long)
- **Response:** `ProductResponse`

### DELETE /product/{code}
- **Description:** Delete a product by code.
- **Path Variable:** `code` (String)
- **Response:** Empty response body with 200 OK status.

### PUT /product/{code}
- **Description:** Update a product.
- **Path Variable:** `code` (String)
- **Request Body:** `ProductRequest`
- **Response:** `ProductResponse`

## Role API

### POST /roles
- **Description:** Create a new role.
- **Request Body:** `RoleRequest`
- **Response:** `RoleResponse`

### GET /roles
- **Description:** Get all roles.
- **Response:** List of `RoleResponse` objects.

### DELETE /roles/{id}
- **Description:** Delete a role by ID.
- **Path Variable:** `id` (Long)
- **Response:** Empty response body with 200 OK status.

### PUT /roles/{roleID}
- **Description:** Update a role.
- **Path Variable:** `roleID` (Long)
- **Request Body:** `RoleRequest`
- **Response:** `RoleResponse`

## Size API

### GET /size
- **Description:** Get all sizes.
- **Response:** List of `SizeResponse` objects.

### DELETE /size/{code}
- **Description:** Delete a size by code.
- **Path Variable:** `code` (String)
- **Response:** `SizeResponse` of the deleted size.

### POST /size
- **Description:** Create a new size.
- **Request Body:** `SizeRequest`
- **Response:** `SizeResponse`

### PUT /size/{code}
- **Description:** Update a size.
- **Path Variable:** `code` (String)
- **Request Body:** `SizeRequest`
- **Response:** `SizeResponse`

## Statistic API

### GET /statistic
- **Description:** Get general statistics.
- **Query Parameter:** `type` (String) - include "USER", "PRODUCT"
- **Response:** `StatisticResponse`
```json
{
    "totalUsers": 100,
    "totalProducts": 500
}
```

### GET /statistic/bills
- **Description:** Get bill statistics.
- **Query Parameter:** `type` (String) - include "STATISTIC_BILL_90_DAYS", "STATISTIC_BILL_6_MONTHS", "STATISTIC_BILL_3_YEARS"
- **Response:** List of `StatisticResult`
```json
[
    {
        "time": "2024-05-23",
        "revenue": 5000.0,
        "totalBills": 10
    },
    {
        "time": "2024-05-24",
        "revenue": 7500.0,
        "totalBills": 15
    }
]
```

## User API

### GET /users/myInfo
- **Description:** Get the information of the currently logged-in user.
- **Response:** `UserResponse`

### PUT /users/{code}
- **Description:** Update the information of the currently logged-in user.
- **Path Variable:** `code` (String)
- **Request Body:** `UserUpdateRequest`
- **Response:** `UserResponse`

### DELETE /users/{code}
- **Description:** Delete the account of the currently logged-in user.
- **Path Variable:** `code` (String)
- **Response:** `UserResponse` of the deleted user.

### POST /users/register
- **Description:** Register a new user account.
- **Request Body:** `UserCreationRequest` (multipart/form-data)
- **Response:** `UserResponse`
- **Query Parameters:** pageIndex (int, optional, default: 1), pageSize (int, optional, default: 10), keyword (String, optional)
- **Request Body:** None
- **Response:** Paginated list of UserResponse objects

### GET /admin/find/{code}
- **Request Body:** None

### PUT /admin/update/{code}
- **Request Body:** None

### DELETE /admin/delete/{code}
- **Request Body:** None

## Authentication API

### POST /auth/token
- **Request Body:** AuthenticationRequest
`json
{
}
`

### POST /auth/introspect
- **Request Body:** IntrospectRequest
`json
{
}
`

### POST /auth/logout
- **Request Body:** LogoutRequest
`json
{
}
`

### POST /auth/refresh
- **Request Body:** RefeshRequest
`json
{
}
`

### POST /auth/forgot-password
- **Query Parameters:** email (String), username (String)
- **Request Body:** None

### POST /auth/verify-code
- **Query Parameters:** email (String), token (String)
- **Request Body:** None

### POST /auth/reset-password
- **Query Parameters:** email (String), newPassword (String)
- **Request Body:** None

## Bill API

### POST /bills
- **Description:** Create a new bill
- **Request Body:** BillCreateRequest
```json
{
    "paymentId": 1,
    "customerId": 1,
    "feeShip": 25.0,
    "customerName": "Nguyễn Văn A",
    "phone": "0987654321",
    "email": "nguyenvana@example.com",
    "note": "Giao hàng nhanh",
    "totalMoney": 1500.0,
    "address": "123 Đường ABC, Quận 1, TP.HCM"
}
```
- **Response:**
```json
{
    "id": 2,
    "paymentId": 1,
    "customerId": 1,
    "staffId": null,
    "code": "HD2",
    "feeShip": 25.0,
    "customerName": "Nguyễn Văn A",
    "phone": "0987654321",
    "email": "nguyenvana@example.com",
    "note": "Giao hàng nhanh",
    "totalMoney": 1500.0,
    "status": "Chờ xác nhận",
    "deleted": false,
    "createdDate": "2024-05-23T10:00:00",
    "updatedDate": null,
    "updatedBy": null,
    "createdBy": "admin",
    "address": "123 Đường ABC, Quận 1, TP.HCM"
}
```

### GET /bills
- **Description:** Retrieve all bills (paginated)
- **Query Parameters:**
    - `pageIndex` (int, optional, default: 1)
    - `pageSize` (int, optional, default: 10)
- **Request Body:** None
- **Response:** Paginated list of BillResponse objects

### GET /bills/{id}
- **Description:** Retrieve a specific bill by its ID
- **Path Variables:** id (Long)
- **Request Body:** None
- **Response:**
```json
{
    "id": 1,
    "paymentId": 1,
    "customerId": 1,
    "staffId": 1,
    "code": "HD001",
    "feeShip": 25.0,
    "customerName": "Nguyễn Văn A",
    "phone": "0987654321",
    "email": "nguyenvana@example.com",
    "note": "Giao hàng nhanh",
    "totalMoney": 1500.0,
    "status": "Đang xử lý",
    "deleted": false,
    "createdDate": "2024-05-22T10:00:00",
    "updatedDate": "2024-05-22T10:00:00",
    "updatedBy": "admin",
    "createdBy": "admin",
    "address": "123 Đường ABC, Quận 1, TP.HCM"
}
```

### GET /bills/user/{customerId}
- **Description:** Retrieve all bills for a specific customer (paginated)
- **Path Variables:** customerId (Long)
- **Query Parameters:**
    - `pageIndex` (int, optional, default: 1)
    - `pageSize` (int, optional, default: 10)
- **Request Body:** None
- **Response:** Paginated list of BillResponse objects

### PUT /bills/{id}
- **Description:** Update an existing bill
- **Path Variables:** id (Long)
- **Request Body:** BillUpdateRequest
```json
{
    "status": "Đã giao hàng",
    "customerName": "Nguyễn Văn B",
    "phone": "0912345678",
    "email": "nguyenvanb@example.com",
    "address": "456 Đường XYZ, Quận 2, TP.HCM",
    "note": "Khách đã nhận hàng"
}
```
- **Response:** Returns the updated BillResponse object

### DELETE /bills/{id}
- **Description:** Soft delete a bill
- **Path Variables:** id (Long)
- **Request Body:** None
- **Response:** Empty response body with 200 OK status

## CartDetail API

### POST /cart-detail
- **Request Body:** CartDetailRequest
`json
{
}
`

### DELETE /cart-detail
- **Request Body:** None

## Category API

### POST /category
- **Request Body:** CategoryRequest
`json
{
}
`

### GET /category
- **Request Body:** None

### DELETE /category/{code}
- **Request Body:** None

### PUT /category/{code}
- **Request Body:** None

### GET /category/{page}
- **Request Body:** None

### GET /category/totalPage
- **Request Body:** None

### GET /category/find
- **Request Body:** None

### GET /category/findTotalPage
- **Request Body:** None

## Material API

### GET /material
- **Request Body:** None

### DELETE /material/{code}
- **Request Body:** None

### POST /material
- **Request Body:** None

### PUT /material/{code}
- **Request Body:** None

## Momo API

### POST /momo
- **Request Body:** None

### GET /momo/order-status
- **Request Body:** String
`json
// No explicit structure found
`

## Payment API

### POST /payment/submitOrder
- **Request Body:** None

### GET /payment/vnpay-payment
- **Request Body:** None

## Permission API

### POST /permissions
- **Request Body:** PermissionRequest
`json
{
}
`

### GET /permissions
- **Request Body:** None

### DELETE /permissions/{code}
- **Request Body:** None

## Product API

### POST /product
- **Request Body:** ProductRequest
`json
{
}
`

### GET /product
- **Query Parameters:**
    - `pageIndex` (int, optional, default: 1)
    - `pageSize` (int, optional, default: 10)
    - `keyword` (String, optional) - Search by product description
    - `minPrice` (BigDecimal, optional) - Minimum price
    - `maxPrice` (BigDecimal, optional) - Maximum price
    - `categoryId` (Long, optional) - Filter by category ID
    - `sortBy` (String, optional) - Sort by: `HEIGHT`, `NAME`, `UPDATED_DATE`, `PRICE`, `WEIGHT`
    - `sortDirection` (String, optional) - Sort direction: `ASC`, `DESC`
- **Request Body:** None
- **Response:** Paginated list of ProductResponse objects

### GET /product/{id}
- **Path Variables:** id (Long)
- **Request Body:** None

### DELETE /product/{code}
- **Request Body:** None

### PUT /product/{code}
- **Request Body:** None

## Role API

### POST /roles
- **Request Body:** RoleRequest
`json
{
}
`

### GET /roles
- **Request Body:** None

### DELETE /roles/{id}
- **Request Body:** None

### PUT /roles/{roleID}
- **Request Body:** None

## User API

### GET /users/myInfo
- **Request Body:** None

### PUT /users/{code}
- **Request Body:** None

### DELETE /users/{code}
- **Request Body:** None

### POST /users/register
- **Request Body:** None