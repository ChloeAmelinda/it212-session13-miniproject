# Software Requirements Specification và Thiết kế hệ thống Smart E-Shop TechNova

**Tên hệ thống:** Smart E-Shop TechNova  
**Loại tài liệu:** Software Requirements Specification kết hợp đặc tả thiết kế hệ thống  
**Phiên bản:** 1.0  
**Ngữ cảnh đồ án:** Ứng dụng AI trong phân tích và phát triển hệ thống Web Service  

---

## 1. Introduction

### 1.1 Purpose

Tài liệu này đặc tả yêu cầu phần mềm và mô hình thiết kế tổng quan cho hệ thống **Smart E-Shop TechNova**. Tài liệu được xây dựng nhằm chuẩn hóa yêu cầu nghiệp vụ, mô tả chức năng hệ thống, xác định các yêu cầu phi chức năng, đồng thời cung cấp các mô hình hệ thống ở mức phân tích như Use Case Diagram và ERD.

Tài liệu là cơ sở để nhóm phát triển thiết kế API, xây dựng cơ sở dữ liệu, triển khai giao diện người dùng và kiểm thử hệ thống.

### 1.2 Scope

Smart E-Shop TechNova là hệ thống web bán lẻ thiết bị điện tử, tập trung vào các chức năng cốt lõi:

| Nhóm chức năng | Phạm vi |
|---|---|
| Khách truy cập | Xem danh sách sản phẩm, xem chi tiết sản phẩm, đăng ký, đăng nhập. |
| Khách hàng | Thêm sản phẩm vào giỏ hàng, thanh toán đơn hàng. |
| Nhân viên | Quản lý thông tin sản phẩm. |
| Quản lý | Quản lý người dùng, cấp quyền, xem thống kê doanh thu. |
| Hệ thống | Xác thực, phân quyền, bảo vệ dữ liệu khách hàng, đảm bảo hiệu năng API và khả năng mở rộng cơ sở dữ liệu. |

Các nghiệp vụ như giao hàng chi tiết, đổi trả, khuyến mãi phức tạp, chăm sóc khách hàng, CRM và kế toán chuyên sâu chưa thuộc phạm vi chính của tài liệu này.

### 1.3 Definitions

| Thuật ngữ | Định nghĩa |
|---|---|
| Guest | Người dùng chưa đăng nhập, có thể xem sản phẩm và đăng ký tài khoản. |
| Customer | Người dùng đã đăng ký và đăng nhập, có quyền mua hàng. |
| Staff | Nhân viên nội bộ, phụ trách quản lý sản phẩm. |
| Manager | Người quản lý, có quyền xem thống kê doanh thu và cấp quyền cho nhân viên. |
| Admin Page | Khu vực quản trị dành cho Staff và Manager. |
| Product | Sản phẩm điện tử được bán trên hệ thống, ví dụ điện thoại, laptop. |
| Cart | Giỏ hàng tạm thời chứa các sản phẩm khách hàng muốn mua. |
| Order | Đơn hàng được tạo khi khách hàng thực hiện thanh toán. |
| RBAC | Role-Based Access Control, cơ chế kiểm soát truy cập dựa trên vai trò. |
| API | Application Programming Interface, giao diện lập trình ứng dụng phục vụ trao đổi dữ liệu giữa client và server. |
| ERD | Entity Relationship Diagram, sơ đồ mô tả thực thể dữ liệu và quan hệ giữa các thực thể. |

### 1.4 References

| Mã | Tài liệu tham chiếu |
|---|---|
| REF-01 | Yêu cầu thô từ khách hàng TechNova. |
| REF-02 | Tài liệu phân tích yêu cầu hệ thống Smart E-Shop TechNova ở bước trước. |
| REF-03 | IEEE 830-style Software Requirements Specification structure. |

### 1.5 Overview

Tài liệu gồm các phần chính:

| Phần | Nội dung |
|---|---|
| Introduction | Mục đích, phạm vi, thuật ngữ, tài liệu tham chiếu. |
| Overall Description | Mô tả tổng quan sản phẩm, nhóm người dùng, môi trường vận hành, ràng buộc và giả định. |
| Specific Requirements | Yêu cầu chức năng, phi chức năng, bảo mật, hiệu năng và cơ sở dữ liệu. |
| System Models | Use Case Diagram và ERD bằng Mermaid. |
| Acceptance Criteria | Tiêu chí nghiệm thu hệ thống. |

---

## 2. Overall Description

### 2.1 Product Perspective

Smart E-Shop TechNova là một hệ thống web service phục vụ hoạt động bán lẻ thiết bị điện tử. Hệ thống thay thế quy trình quản lý thủ công bằng sổ sách và Excel, chuyển sang mô hình quản lý tập trung thông qua website, API và cơ sở dữ liệu.

Hệ thống có thể được nhìn ở ba lớp chính:

| Lớp | Mô tả |
|---|---|
| Presentation Layer | Giao diện web cho Guest, Customer, Staff và Manager. |
| Application/API Layer | Xử lý nghiệp vụ đăng nhập, phân quyền, sản phẩm, giỏ hàng, đơn hàng, thanh toán và thống kê. |
| Data Layer | Lưu trữ dữ liệu người dùng, vai trò, sản phẩm, đơn hàng và chi tiết đơn hàng. |

### 2.2 Product Functions

| Mã nhóm | Nhóm chức năng | Mô tả |
|---|---|---|
| PF-01 | Xem sản phẩm | Guest và Customer có thể xem danh sách và chi tiết sản phẩm. |
| PF-02 | Quản lý tài khoản | Guest có thể đăng ký; người dùng đã có tài khoản có thể đăng nhập. |
| PF-03 | Giỏ hàng và thanh toán | Customer có thể thêm sản phẩm vào giỏ hàng và thực hiện thanh toán. |
| PF-04 | Quản lý sản phẩm | Staff có quyền thêm, sửa, xóa sản phẩm trong trang quản trị. |
| PF-05 | Quản lý người dùng và quyền | Manager có quyền quản lý người dùng nội bộ và cấp quyền phù hợp. |
| PF-06 | Thống kê doanh thu | Manager có thể xem doanh thu theo khoảng thời gian. |
| PF-07 | Kiểm soát bảo mật | Hệ thống kiểm tra xác thực, phân quyền và từ chối truy cập trái phép. |

### 2.3 User Classes and Characteristics

| Lớp người dùng | Đặc điểm | Quyền chính |
|---|---|---|
| Guest | Người dùng chưa có phiên đăng nhập. | Xem sản phẩm, đăng ký, đăng nhập. |
| Customer | Người dùng đã đăng ký tài khoản và đăng nhập. | Xem sản phẩm, thêm vào giỏ hàng, thanh toán. |
| Staff | Nhân viên nội bộ phụ trách dữ liệu sản phẩm. | Truy cập Admin, quản lý sản phẩm. |
| Manager | Người quản lý có quyền cao hơn Staff. | Truy cập Admin, xem thống kê doanh thu, quản lý người dùng và cấp quyền. |

### 2.4 Operating Environment

| Thành phần | Mô tả môi trường dự kiến |
|---|---|
| Client | Trình duyệt web phổ biến như Chrome, Edge, Firefox. |
| Server | Máy chủ ứng dụng cung cấp RESTful API hoặc Web API tương đương. |
| Database | Hệ quản trị cơ sở dữ liệu quan hệ như PostgreSQL, MySQL hoặc tương đương. |
| Network | Môi trường triển khai thực tế sử dụng HTTPS. |
| Deployment | Có thể triển khai trên máy chủ nội bộ hoặc nền tảng cloud tùy điều kiện đồ án. |

### 2.5 Design and Implementation Constraints

| Mã | Ràng buộc | Mô tả |
|---|---|---|
| CON-01 | Bảo mật tài khoản | Mật khẩu không được lưu dưới dạng văn bản thuần. |
| CON-02 | Phân quyền | Hệ thống phải áp dụng cơ chế phân quyền theo vai trò. |
| CON-03 | Tách quyền truy cập | Customer và Guest không được truy cập trang Admin. |
| CON-04 | Tính nhất quán dữ liệu | Đơn hàng và chi tiết đơn hàng phải được lưu nhất quán. |
| CON-05 | Hiệu năng | API cần được thiết kế để đáp ứng lượng truy cập lớn. |
| CON-06 | Phạm vi đồ án | Không mở rộng sang các nghiệp vụ phức tạp ngoài yêu cầu chính như CRM, kế toán, đổi trả chuyên sâu. |

### 2.6 Assumptions and Dependencies

| Mã | Giả định / phụ thuộc | Mô tả |
|---|---|---|
| ASM-01 | Phạm vi sản phẩm | Giai đoạn đầu tập trung vào thiết bị điện tử như điện thoại và laptop. |
| ASM-02 | Tài khoản mua hàng | Khách hàng phải đăng ký và đăng nhập trước khi thanh toán. |
| ASM-03 | Thanh toán | Hệ thống hỗ trợ thanh toán ở mức cơ bản; cổng thanh toán cụ thể có thể xác định sau. |
| ASM-04 | Vai trò người dùng | Hệ thống sử dụng các vai trò chính: Guest, Customer, Staff, Manager. |
| ASM-05 | Thống kê doanh thu | Doanh thu được tính từ các đơn hàng thanh toán thành công. |
| ASM-06 | Khả năng mở rộng | Chỉ tiêu tải cụ thể chưa được khách hàng cung cấp, do đó hệ thống cần thiết kế theo hướng có thể mở rộng. |

---

## 3. Specific Requirements

### 3.1 Functional Requirements

| Mã FR | Tên yêu cầu | Mô tả | Actor | Ưu tiên |
|---|---|---|---|---|
| FR-01 | Xem sản phẩm | Hệ thống cho phép Guest và Customer xem danh sách sản phẩm đang bán. | Guest, Customer | Cao |
| FR-02 | Xem chi tiết sản phẩm | Hệ thống cho phép xem thông tin chi tiết gồm tên, mô tả, giá, hình ảnh và số lượng tồn kho. | Guest, Customer | Cao |
| FR-03 | Đăng ký | Guest có thể tạo tài khoản bằng thông tin hợp lệ. | Guest | Cao |
| FR-04 | Đăng nhập | Người dùng có tài khoản có thể đăng nhập để sử dụng chức năng tương ứng với vai trò. | Customer, Staff, Manager | Cao |
| FR-05 | Thêm vào giỏ hàng | Customer có thể thêm sản phẩm còn hàng vào giỏ hàng. | Customer | Cao |
| FR-06 | Thanh toán | Customer có thể tạo đơn hàng và thực hiện thanh toán cho các sản phẩm đã chọn. | Customer | Cao |
| FR-07 | Quản lý sản phẩm | Staff có thể thêm, sửa, xóa sản phẩm trong trang Admin. | Staff | Cao |
| FR-08 | Quản lý người dùng / cấp quyền | Manager có thể quản lý người dùng nội bộ và cấp vai trò phù hợp cho nhân viên. | Manager | Cao |
| FR-09 | Xem thống kê doanh thu | Manager có thể xem thống kê doanh thu theo khoảng thời gian. | Manager | Cao |
| FR-10 | Kiểm soát truy cập Admin | Hệ thống chỉ cho phép Staff và Manager truy cập khu vực Admin. | Staff, Manager | Cao |
| FR-11 | Từ chối truy cập trái phép | Hệ thống từ chối truy cập Admin đối với Guest và Customer. | Guest, Customer | Cao |
| FR-12 | Quản lý phiên đăng nhập | Hệ thống duy trì phiên đăng nhập hợp lệ và yêu cầu đăng nhập lại khi phiên hết hạn. | Customer, Staff, Manager | Cao |

### 3.2 Non-functional Requirements

| Mã NFR | Nhóm yêu cầu | Mô tả | Ưu tiên |
|---|---|---|---|
| NFR-01 | Tính dễ sử dụng | Giao diện cần rõ ràng, dễ thao tác cho khách hàng và nhân viên. | Trung bình |
| NFR-02 | Tính bảo trì | Cấu trúc hệ thống cần phân tách rõ các module để dễ bảo trì và mở rộng. | Trung bình |
| NFR-03 | Tính sẵn sàng | Hệ thống cần hạn chế gián đoạn trong quá trình vận hành. | Trung bình |
| NFR-04 | Tính toàn vẹn | Dữ liệu đơn hàng, người dùng, sản phẩm và thanh toán phải nhất quán. | Cao |
| NFR-05 | Khả năng mở rộng | Hệ thống cần có khả năng mở rộng khi số lượng người dùng và đơn hàng tăng. | Cao |
| NFR-06 | Khả năng ghi log | Hệ thống cần ghi nhận các sự kiện quan trọng như đăng nhập, thao tác Admin, tạo đơn hàng và lỗi hệ thống. | Trung bình |
| NFR-07 | Tương thích trình duyệt | Website cần hoạt động ổn định trên các trình duyệt phổ biến. | Trung bình |

### 3.3 Security Requirements

| Mã SEC | Yêu cầu bảo mật | Mô tả |
|---|---|---|
| SEC-01 | Bảo mật mật khẩu | Mật khẩu người dùng phải được băm an toàn trước khi lưu vào cơ sở dữ liệu. |
| SEC-02 | Xác thực người dùng | Các chức năng mua hàng, quản trị sản phẩm, cấp quyền và xem doanh thu yêu cầu đăng nhập. |
| SEC-03 | Phân quyền theo vai trò | Hệ thống sử dụng RBAC để phân biệt quyền của Customer, Staff và Manager. |
| SEC-04 | Chặn truy cập Admin | Guest và Customer không được truy cập các API và giao diện thuộc khu vực Admin. |
| SEC-05 | Bảo vệ dữ liệu cá nhân | Thông tin cá nhân của khách hàng chỉ được truy cập bởi người dùng có quyền hợp lệ. |
| SEC-06 | Bảo mật truyền dữ liệu | Môi trường triển khai thực tế phải sử dụng HTTPS để giảm rủi ro lộ dữ liệu trên đường truyền. |
| SEC-07 | Ghi nhận sự kiện nhạy cảm | Hệ thống cần ghi log các hành động như đăng nhập, thay đổi quyền và thao tác quản lý sản phẩm. |

### 3.4 Performance Requirements

| Mã PERF | Yêu cầu hiệu năng | Mô tả |
|---|---|---|
| PERF-01 | Phản hồi API phổ biến | Các API thường dùng như xem sản phẩm, đăng nhập và thêm vào giỏ hàng cần có thời gian phản hồi nhanh trong điều kiện tải thông thường. |
| PERF-02 | Tối ưu truy vấn sản phẩm | Danh sách sản phẩm cần hỗ trợ truy vấn hiệu quả thông qua phân trang và chỉ mục dữ liệu phù hợp. |
| PERF-03 | Hỗ trợ truy cập đồng thời | Kiến trúc hệ thống cần có khả năng hỗ trợ lượng lớn người dùng truy cập cùng lúc theo yêu cầu mở rộng của khách hàng. |
| PERF-04 | Ổn định cơ sở dữ liệu | Cơ sở dữ liệu cần được thiết kế với khóa chính, khóa ngoại và ràng buộc phù hợp để giảm lỗi dữ liệu và đảm bảo truy vấn ổn định. |
| PERF-05 | Khả năng mở rộng hạ tầng | Hệ thống nên cho phép mở rộng tài nguyên máy chủ hoặc tách lớp ứng dụng và cơ sở dữ liệu khi tải tăng. |

### 3.5 Database Requirements

| Mã DBR | Yêu cầu cơ sở dữ liệu | Mô tả |
|---|---|---|
| DBR-01 | Lưu người dùng | Cơ sở dữ liệu phải lưu thông tin tài khoản người dùng trong bảng Users. |
| DBR-02 | Lưu vai trò | Cơ sở dữ liệu phải lưu danh sách vai trò trong bảng Roles. |
| DBR-03 | Quan hệ người dùng - vai trò | Nếu một người dùng có thể có nhiều vai trò, hệ thống sử dụng bảng trung gian User_Roles. |
| DBR-04 | Lưu sản phẩm | Cơ sở dữ liệu phải lưu thông tin sản phẩm trong bảng Products. |
| DBR-05 | Lưu đơn hàng | Cơ sở dữ liệu phải lưu thông tin đơn hàng trong bảng Orders. |
| DBR-06 | Lưu chi tiết đơn hàng | Cơ sở dữ liệu phải lưu từng sản phẩm thuộc đơn hàng trong bảng Order_Items. |
| DBR-07 | Ràng buộc khóa ngoại | Các bảng liên quan phải có khóa ngoại để đảm bảo tính toàn vẹn tham chiếu. |
| DBR-08 | Trạng thái dữ liệu | Các bảng nghiệp vụ cần có trạng thái phù hợp, ví dụ trạng thái sản phẩm, trạng thái đơn hàng và trạng thái thanh toán. |
| DBR-09 | Dữ liệu thời gian | Các bảng chính cần có thông tin thời gian tạo và cập nhật để phục vụ quản trị và kiểm tra. |

---

## 4. System Models

### 4.1 Use Case Diagram bằng Mermaid

```mermaid
flowchart LR
    Guest[Guest]
    Customer[Customer]
    Staff[Staff]
    Manager[Manager]

    subgraph System["Smart E-Shop TechNova"]
        UC01(("Xem sản phẩm"))
        UC02(("Đăng ký"))
        UC03(("Đăng nhập"))
        UC04(("Thêm vào giỏ hàng"))
        UC05(("Thanh toán"))
        UC06(("Quản lý sản phẩm"))
        UC07(("Quản lý người dùng / cấp quyền"))
        UC08(("Xem thống kê doanh thu"))
    end

    Guest --> UC01
    Guest --> UC02
    Guest --> UC03

    Customer --> UC01
    Customer --> UC03
    Customer --> UC04
    Customer --> UC05

    Staff --> UC03
    Staff --> UC06

    Manager --> UC03
    Manager --> UC07
    Manager --> UC08
```

### 4.2 Đặc tả Use Case tổng quan

| Mã UC | Use Case | Actor chính | Tiền điều kiện | Kết quả chính |
|---|---|---|---|---|
| UC-01 | Xem sản phẩm | Guest, Customer | Hệ thống có dữ liệu sản phẩm. | Người dùng xem được danh sách hoặc chi tiết sản phẩm. |
| UC-02 | Đăng ký | Guest | Guest chưa có tài khoản. | Tài khoản Customer được tạo. |
| UC-03 | Đăng nhập | Customer, Staff, Manager | Người dùng có tài khoản hợp lệ. | Người dùng được cấp phiên đăng nhập và quyền tương ứng. |
| UC-04 | Thêm vào giỏ hàng | Customer | Customer đã đăng nhập; sản phẩm còn hàng. | Sản phẩm được thêm vào giỏ hàng. |
| UC-05 | Thanh toán | Customer | Customer đã đăng nhập; giỏ hàng có sản phẩm. | Đơn hàng được tạo và ghi nhận trạng thái thanh toán. |
| UC-06 | Quản lý sản phẩm | Staff | Staff đã đăng nhập và có quyền quản lý sản phẩm. | Sản phẩm được thêm, sửa hoặc xóa. |
| UC-07 | Quản lý người dùng / cấp quyền | Manager | Manager đã đăng nhập. | Quyền người dùng được cập nhật. |
| UC-08 | Xem thống kê doanh thu | Manager | Manager đã đăng nhập. | Báo cáo doanh thu được hiển thị theo khoảng thời gian. |

### 4.3 ERD bằng Mermaid

```mermaid
erDiagram
    USERS {
        bigint user_id PK
        varchar full_name
        varchar email UK
        varchar phone
        varchar password_hash
        varchar status
        datetime created_at
        datetime updated_at
    }

    ROLES {
        bigint role_id PK
        varchar role_name UK
        varchar description
        datetime created_at
    }

    USER_ROLES {
        bigint user_id PK, FK
        bigint role_id PK, FK
        datetime assigned_at
    }

    PRODUCTS {
        bigint product_id PK
        varchar product_name
        varchar category
        text description
        decimal price
        int stock_quantity
        varchar image_url
        varchar status
        datetime created_at
        datetime updated_at
    }

    ORDERS {
        bigint order_id PK
        bigint user_id FK
        decimal total_amount
        varchar order_status
        varchar payment_status
        datetime ordered_at
        datetime updated_at
    }

    ORDER_ITEMS {
        bigint order_item_id PK
        bigint order_id FK
        bigint product_id FK
        int quantity
        decimal unit_price
        decimal line_total
    }

    USERS ||--o{ USER_ROLES : "được gán"
    ROLES ||--o{ USER_ROLES : "bao gồm"
    USERS ||--o{ ORDERS : "đặt"
    ORDERS ||--|{ ORDER_ITEMS : "gồm"
    PRODUCTS ||--o{ ORDER_ITEMS : "xuất hiện trong"
```

### 4.4 Mô tả bảng dữ liệu

| Bảng | Mục đích | Khóa chính | Khóa ngoại |
|---|---|---|---|
| Users | Lưu thông tin tài khoản người dùng. | user_id | Không có |
| Roles | Lưu danh sách vai trò trong hệ thống. | role_id | Không có |
| User_Roles | Lưu quan hệ nhiều-nhiều giữa Users và Roles. | user_id, role_id | user_id tham chiếu Users; role_id tham chiếu Roles |
| Products | Lưu thông tin sản phẩm điện tử. | product_id | Không có |
| Orders | Lưu thông tin đơn hàng của khách hàng. | order_id | user_id tham chiếu Users |
| Order_Items | Lưu chi tiết từng sản phẩm trong đơn hàng. | order_item_id | order_id tham chiếu Orders; product_id tham chiếu Products |

### 4.5 Cardinality

| Quan hệ | Cardinality | Ý nghĩa |
|---|---|---|
| Users - User_Roles | 1 - N | Một người dùng có thể được gán một hoặc nhiều vai trò. |
| Roles - User_Roles | 1 - N | Một vai trò có thể được gán cho nhiều người dùng. |
| Users - Orders | 1 - N | Một khách hàng có thể đặt nhiều đơn hàng. |
| Orders - Order_Items | 1 - N | Một đơn hàng gồm một hoặc nhiều dòng chi tiết đơn hàng. |
| Products - Order_Items | 1 - N | Một sản phẩm có thể xuất hiện trong nhiều chi tiết đơn hàng khác nhau. |

---

## 5. Acceptance Criteria

| Mã AC | Tiêu chí nghiệm thu | Điều kiện đạt |
|---|---|---|
| AC-01 | Guest xem sản phẩm | Guest có thể xem danh sách và chi tiết sản phẩm mà không cần đăng nhập. |
| AC-02 | Guest đăng ký | Guest có thể tạo tài khoản với thông tin hợp lệ và hệ thống lưu tài khoản thành công. |
| AC-03 | Người dùng đăng nhập | Customer, Staff và Manager có thể đăng nhập bằng tài khoản hợp lệ. |
| AC-04 | Customer mua hàng | Customer đã đăng nhập có thể thêm sản phẩm vào giỏ hàng và thực hiện thanh toán. |
| AC-05 | Staff quản lý sản phẩm | Staff có thể thêm, sửa, xóa sản phẩm trong trang Admin. |
| AC-06 | Manager cấp quyền | Manager có thể thay đổi vai trò của người dùng nội bộ theo quyền được phép. |
| AC-07 | Manager xem doanh thu | Manager có thể xem thống kê doanh thu theo khoảng thời gian. |
| AC-08 | Chặn truy cập Admin | Guest và Customer không thể truy cập trang Admin hoặc API quản trị. |
| AC-09 | Bảo mật mật khẩu | Mật khẩu trong cơ sở dữ liệu không được lưu dưới dạng văn bản thuần. |
| AC-10 | Phân quyền đúng vai trò | Chức năng quản lý sản phẩm chỉ khả dụng với Staff; chức năng cấp quyền và xem doanh thu chỉ khả dụng với Manager. |
| AC-11 | Toàn vẹn đơn hàng | Mỗi Order phải có Customer hợp lệ và mỗi Order_Item phải tham chiếu đúng Order và Product. |
| AC-12 | Sơ đồ hệ thống | Tài liệu phải có Use Case Diagram và ERD bằng Mermaid, thể hiện đầy đủ actors, use cases, bảng dữ liệu và cardinality cốt lõi. |

---

## 6. Kết luận

Tài liệu này chuẩn hóa đặc tả hệ thống Smart E-Shop TechNova theo định hướng SRS, đồng thời bổ sung hai mô hình phân tích quan trọng là Use Case Diagram và ERD. Nội dung tài liệu tập trung vào phạm vi cốt lõi của hệ thống bán hàng trực tuyến, bao gồm quản lý tài khoản, sản phẩm, giỏ hàng, thanh toán, phân quyền, thống kê doanh thu, bảo mật và hiệu năng API.

