Bạn hãy đóng vai trò là Senior Business Analyst kiêm System Analyst.

Tôi đang làm đồ án: “Ứng dụng AI trong phân tích và phát triển hệ thống Web Service”.

Dự án: Smart E-Shop cho công ty bán lẻ thiết bị điện tử TechNova.

Yêu cầu thô từ khách hàng:

"TechNova đang quản lý bán hàng bằng sổ sách và Excel. Giám đốc muốn xây dựng một hệ thống web để bán hàng. Khách hàng có thể xem điện thoại, laptop, thêm sản phẩm vào giỏ hàng rồi thanh toán. Trước khi mua, khách hàng phải đăng ký tài khoản và đăng nhập. Hệ thống phải bảo mật, không được để lộ thông tin khách.

Nhân viên cần có trang quản trị Admin. Nhân viên kho chỉ được thêm, sửa, xóa sản phẩm. Quản lý được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được truy cập trang Admin. Hệ thống dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập."

Nhiệm vụ của bạn:

1. Chuẩn hóa yêu cầu thô thành yêu cầu rõ ràng.
2. Xác định đầy đủ Actors của hệ thống.
3. Phân tích Functional Requirements, đánh mã FR-01, FR-02...
4. Phân tích Non-functional Requirements, đánh mã NFR-01, NFR-02...
5. Xác định các module chính của hệ thống.
6. Chỉ ra các điểm còn mơ hồ trong yêu cầu khách hàng và đề xuất giả định hợp lý.
7. Trình bày kết quả dưới dạng bảng rõ ràng, có thể đưa vào tài liệu SRS.

Yêu cầu đầu ra:

* Viết bằng tiếng Việt.
* Văn phong học thuật, phù hợp đồ án sinh viên.
* Không viết code ở bước này.
* Không tự ý thêm nghiệp vụ quá phức tạp ngoài phạm vi đề bài.
Tiếp tục đóng vai trò Senior System Analyst.

Dựa trên phân tích nghiệp vụ của hệ thống Smart E-Shop TechNova ở bước trước, hãy tạo tài liệu thiết kế và đặc tả hệ thống.

Yêu cầu thực hiện:

PHẦN 1: Use Case Diagram

* Sinh mã Mermaid cho sơ đồ Use Case tổng quan.
* Actors bắt buộc gồm:

  * Guest
  * Customer
  * Staff
  * Manager
* Use case cần có:

  * Xem sản phẩm
  * Đăng ký
  * Đăng nhập
  * Thêm vào giỏ hàng
  * Thanh toán
  * Quản lý sản phẩm
  * Quản lý người dùng / cấp quyền
  * Xem thống kê doanh thu

PHẦN 2: ERD

* Sinh mã Mermaid ERD cho cơ sở dữ liệu.
* Các bảng cốt lõi bắt buộc:

  * Users
  * Roles
  * Products
  * Orders
  * Order_Items
* Nếu cần thiết có thể thêm bảng trung gian User_Roles để xử lý quan hệ nhiều-nhiều giữa Users và Roles.
* Mỗi bảng cần có:

  * Primary Key
  * Foreign Key
  * Các thuộc tính quan trọng
  * Cardinality rõ ràng

PHẦN 3: Tài liệu SRS chuẩn IEEE
Hãy tổng hợp thành tài liệu Software Requirements Specification theo cấu trúc:

1. Introduction

   * Purpose
   * Scope
   * Definitions
   * References
   * Overview

2. Overall Description

   * Product Perspective
   * Product Functions
   * User Classes and Characteristics
   * Operating Environment
   * Design and Implementation Constraints
   * Assumptions and Dependencies

3. Specific Requirements

   * Functional Requirements
   * Non-functional Requirements
   * Security Requirements
   * Performance Requirements
   * Database Requirements

4. System Models

   * Use Case Diagram bằng Mermaid
   * ERD bằng Mermaid

5. Acceptance Criteria

Yêu cầu đầu ra:

* Viết bằng tiếng Việt.
* Định dạng Markdown đẹp, có heading rõ ràng.
* Nội dung đủ chi tiết để đưa vào thư mục 2-Documents.
* Không viết source code backend ở bước này.
Bạn hãy đóng vai trò Senior Java Backend Developer kiêm Mentor hướng dẫn sinh viên làm đồ án.

Dựa trên tài liệu SRS và ERD của hệ thống Smart E-Shop TechNova, hãy giúp tôi xây dựng Backend API bằng Spring Boot.

Trước khi viết code, hãy lập kế hoạch triển khai source code thật rõ ràng.

Yêu cầu kỹ thuật bắt buộc:

1. Công nghệ sử dụng:

   * Java 17 hoặc Java 21
   * Spring Boot 3.x
   * Spring Web
   * Spring Data JPA
   * Spring Security 6
   * JWT
   * MySQL
   * Maven
   * Lombok
   * Bean Validation

2. Kiến trúc package:

   * config
   * controller
   * dto
   * entity
   * exception
   * repository
   * security
   * service
   * mapper

3. Entity bắt buộc:

   * User
   * Role
   * Product
   * Order
   * OrderItem

4. Yêu cầu xử lý N+1 Query:

   * Quan hệ Entity phải dùng FetchType.LAZY.
   * Không dùng FetchType.EAGER tùy tiện.
   * Repository phải có ví dụ dùng @EntityGraph để fetch User kèm Roles.
   * Repository phải có ví dụ dùng @EntityGraph hoặc join fetch để lấy Order kèm OrderItems khi cần.
   * Giải thích ngắn gọn vì sao thiết kế này tránh N+1 Query.

5. Bảo mật:

   * Cấu hình Spring Security 6.
   * Đăng nhập bằng JWT.
   * API public:
     /api/v1/public/**
     Ai cũng truy cập được.
   * API quản lý sản phẩm:
     /api/v1/admin/products/**
     Chỉ STAFF hoặc MANAGER được truy cập.
   * API quản lý người dùng:
     /api/v1/admin/users/**
     Chỉ MANAGER được truy cập.
   * Custom lỗi 401 Unauthorized trả JSON.
   * Custom lỗi 403 Forbidden trả JSON.

6. Core Business Logic:

   * Controller không chứa logic nghiệp vụ.
   * Service xử lý nghiệp vụ.
   * DTO dùng để request/response, không trả Entity trực tiếp.
   * Có validation:

     * Tên sản phẩm không được trống.
     * Giá sản phẩm phải lớn hơn 0.
     * Email đúng định dạng.
     * Password không được trống.
   * Có GlobalExceptionHandler.

Nhiệm vụ của bạn ở bước này:

1. Đề xuất cấu trúc thư mục source code.
2. Liệt kê danh sách file cần tạo.
3. Giải thích thứ tự nên code.
4. Sau đó hãy sinh code lần lượt từng nhóm file:

   * pom.xml
   * application.properties
   * Entity
   * Repository
   * DTO
   * Security
   * Exception
   * Service
   * Controller

Lưu ý:

* Không sinh toàn bộ code quá dài trong một lần nếu dễ lỗi.
* Hãy chia thành từng phần rõ ràng.
* Code phải sạch, dễ hiểu, có comment tiếng Việt khi cần.
* Ưu tiên code chạy được trong IDE.
* Không được bỏ qua JWT, RBAC, EntityGraph và validation.
