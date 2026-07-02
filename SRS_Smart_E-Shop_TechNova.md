# Phân tích yêu cầu hệ thống Smart E-Shop cho TechNova

## 1. Giới thiệu

Tài liệu này trình bày kết quả phân tích yêu cầu cho đồ án: **"Ứng dụng AI trong phân tích và phát triển hệ thống Web Service"**.

Dự án được phân tích là **Smart E-Shop**, một hệ thống web bán lẻ thiết bị điện tử cho công ty **TechNova**. Mục tiêu của hệ thống là hỗ trợ khách hàng xem sản phẩm, đăng ký tài khoản, đăng nhập, thêm sản phẩm vào giỏ hàng và thanh toán; đồng thời cung cấp trang quản trị cho nhân viên nội bộ theo đúng quyền hạn.

## 2. Chuẩn hóa yêu cầu thô

| Mã | Nhóm yêu cầu | Yêu cầu đã chuẩn hóa |
|---|---|---|
| RQ-01 | Bán hàng trực tuyến | Hệ thống cho phép khách hàng truy cập website để xem danh sách sản phẩm thiết bị điện tử như điện thoại, laptop. |
| RQ-02 | Quản lý tài khoản | Khách hàng phải đăng ký tài khoản và đăng nhập trước khi thực hiện mua hàng. |
| RQ-03 | Giỏ hàng | Khách hàng có thể thêm sản phẩm vào giỏ hàng, cập nhật số lượng hoặc xóa sản phẩm khỏi giỏ hàng. |
| RQ-04 | Thanh toán | Khách hàng có thể thực hiện thanh toán cho các sản phẩm trong giỏ hàng. |
| RQ-05 | Quản trị sản phẩm | Nhân viên kho được phép thêm, sửa, xóa thông tin sản phẩm. |
| RQ-06 | Quản lý doanh thu | Quản lý có thể xem thống kê doanh thu của hệ thống. |
| RQ-07 | Quản lý phân quyền | Quản lý có thể cấp quyền cho các nhân viên khác. |
| RQ-08 | Bảo mật truy cập | Khách hàng không được phép truy cập vào trang quản trị Admin. |
| RQ-09 | Bảo mật dữ liệu | Hệ thống phải bảo vệ thông tin cá nhân và thông tin giao dịch của khách hàng. |
| RQ-10 | Hiệu năng và khả năng mở rộng | API và cơ sở dữ liệu phải đáp ứng được lượng truy cập lớn, dự kiến hàng chục ngàn người dùng đồng thời. |

## 3. Actors của hệ thống

| Mã Actor | Actor | Mô tả |
|---|---|---|
| ACT-01 | Khách vãng lai | Người dùng chưa đăng nhập, có thể xem sản phẩm nhưng chưa được mua hàng. |
| ACT-02 | Khách hàng | Người dùng đã đăng ký và đăng nhập, có thể mua hàng trên hệ thống. |
| ACT-03 | Nhân viên kho | Nhân viên nội bộ có quyền quản lý sản phẩm. |
| ACT-04 | Quản lý | Người có quyền xem thống kê doanh thu và phân quyền cho nhân viên. |
| ACT-05 | Quản trị hệ thống | Tác nhân kỹ thuật chịu trách nhiệm vận hành, cấu hình và giám sát hệ thống. |
| ACT-06 | Cổng thanh toán | Hệ thống bên ngoài hỗ trợ xử lý giao dịch thanh toán, nếu thanh toán online được áp dụng. |

## 4. Functional Requirements

| Mã FR | Tên yêu cầu | Mô tả chi tiết | Actor liên quan | Mức ưu tiên |
|---|---|---|---|---|
| FR-01 | Xem danh sách sản phẩm | Hệ thống cho phép người dùng xem danh sách sản phẩm điện thoại, laptop và các thiết bị điện tử đang bán. | Khách vãng lai, Khách hàng | Cao |
| FR-02 | Xem chi tiết sản phẩm | Hệ thống cho phép người dùng xem thông tin chi tiết sản phẩm như tên, giá, mô tả, hình ảnh, số lượng tồn kho. | Khách vãng lai, Khách hàng | Cao |
| FR-03 | Đăng ký tài khoản | Hệ thống cho phép khách hàng tạo tài khoản bằng các thông tin cần thiết như họ tên, email, số điện thoại, mật khẩu. | Khách vãng lai | Cao |
| FR-04 | Đăng nhập | Hệ thống cho phép người dùng đăng nhập bằng thông tin tài khoản hợp lệ. | Khách hàng, Nhân viên kho, Quản lý | Cao |
| FR-05 | Đăng xuất | Hệ thống cho phép người dùng đăng xuất khỏi tài khoản hiện tại. | Khách hàng, Nhân viên kho, Quản lý | Trung bình |
| FR-06 | Thêm sản phẩm vào giỏ hàng | Khách hàng đã đăng nhập có thể thêm sản phẩm vào giỏ hàng. | Khách hàng | Cao |
| FR-07 | Cập nhật giỏ hàng | Khách hàng có thể thay đổi số lượng hoặc xóa sản phẩm khỏi giỏ hàng. | Khách hàng | Cao |
| FR-08 | Xem giỏ hàng | Khách hàng có thể xem danh sách sản phẩm, số lượng và tổng tiền tạm tính trong giỏ hàng. | Khách hàng | Cao |
| FR-09 | Tạo đơn hàng | Hệ thống cho phép khách hàng tạo đơn hàng từ các sản phẩm trong giỏ hàng. | Khách hàng | Cao |
| FR-10 | Thanh toán đơn hàng | Hệ thống cho phép khách hàng thực hiện thanh toán cho đơn hàng. | Khách hàng, Cổng thanh toán | Cao |
| FR-11 | Quản lý sản phẩm | Nhân viên kho có thể thêm, sửa, xóa thông tin sản phẩm. | Nhân viên kho | Cao |
| FR-12 | Xem danh sách sản phẩm trong Admin | Nhân viên kho và quản lý có thể xem danh sách sản phẩm trong trang quản trị. | Nhân viên kho, Quản lý | Cao |
| FR-13 | Xem thống kê doanh thu | Quản lý có thể xem báo cáo doanh thu theo khoảng thời gian. | Quản lý | Cao |
| FR-14 | Quản lý nhân viên | Quản lý có thể xem danh sách nhân viên trong hệ thống. | Quản lý | Trung bình |
| FR-15 | Cấp quyền nhân viên | Quản lý có thể cấp hoặc thay đổi quyền truy cập cho nhân viên. | Quản lý | Cao |
| FR-16 | Kiểm soát truy cập Admin | Hệ thống chỉ cho phép nhân viên kho, quản lý hoặc tài khoản có quyền hợp lệ truy cập trang Admin. | Nhân viên kho, Quản lý | Cao |
| FR-17 | Từ chối truy cập trái phép | Hệ thống phải từ chối truy cập Admin đối với khách hàng hoặc người dùng không có quyền. | Khách hàng, Khách vãng lai | Cao |
| FR-18 | Quản lý phiên đăng nhập | Hệ thống duy trì phiên đăng nhập hợp lệ và tự động yêu cầu đăng nhập lại khi phiên hết hạn. | Tất cả người dùng | Cao |

## 5. Non-functional Requirements

| Mã NFR | Nhóm yêu cầu | Mô tả chi tiết | Mức ưu tiên |
|---|---|---|---|
| NFR-01 | Bảo mật xác thực | Mật khẩu người dùng phải được lưu trữ dưới dạng mã hóa hoặc băm an toàn, không lưu mật khẩu dạng văn bản thuần. | Cao |
| NFR-02 | Bảo mật phân quyền | Hệ thống phải áp dụng cơ chế phân quyền theo vai trò, ví dụ: khách hàng, nhân viên kho, quản lý. | Cao |
| NFR-03 | Bảo vệ dữ liệu khách hàng | Thông tin cá nhân và thông tin giao dịch của khách hàng không được để lộ cho người không có quyền. | Cao |
| NFR-04 | Bảo mật truyền dữ liệu | Dữ liệu trao đổi giữa client và server phải được bảo vệ bằng HTTPS trong môi trường triển khai thực tế. | Cao |
| NFR-05 | Hiệu năng API | API phải phản hồi nhanh trong các chức năng phổ biến như xem sản phẩm, đăng nhập, thêm giỏ hàng. | Cao |
| NFR-06 | Khả năng chịu tải | Hệ thống cần được thiết kế để hỗ trợ số lượng lớn người dùng truy cập đồng thời. | Cao |
| NFR-07 | Khả năng mở rộng | Kiến trúc hệ thống cần cho phép mở rộng khi số lượng người dùng, sản phẩm và đơn hàng tăng lên. | Cao |
| NFR-08 | Tính sẵn sàng | Hệ thống cần hạn chế thời gian gián đoạn dịch vụ trong quá trình vận hành. | Trung bình |
| NFR-09 | Toàn vẹn dữ liệu | Dữ liệu về đơn hàng, thanh toán, tồn kho và tài khoản phải chính xác, nhất quán. | Cao |
| NFR-10 | Sao lưu dữ liệu | Cơ sở dữ liệu cần có cơ chế sao lưu định kỳ để giảm rủi ro mất dữ liệu. | Trung bình |
| NFR-11 | Khả năng bảo trì | Mã nguồn và cấu trúc hệ thống cần được tổ chức rõ ràng để dễ bảo trì và mở rộng. | Trung bình |
| NFR-12 | Khả năng ghi log | Hệ thống cần ghi nhận các sự kiện quan trọng như đăng nhập, thao tác Admin, tạo đơn hàng, lỗi hệ thống. | Trung bình |
| NFR-13 | Tính dễ sử dụng | Giao diện người dùng cần rõ ràng, dễ thao tác đối với khách hàng và nhân viên. | Trung bình |
| NFR-14 | Tương thích trình duyệt | Website nên hoạt động ổn định trên các trình duyệt phổ biến như Chrome, Edge, Firefox. | Trung bình |

## 6. Các module chính của hệ thống

| Mã Module | Tên module | Chức năng chính |
|---|---|---|
| MOD-01 | Module người dùng và xác thực | Đăng ký, đăng nhập, đăng xuất, quản lý phiên đăng nhập. |
| MOD-02 | Module phân quyền | Kiểm soát quyền truy cập theo vai trò: khách hàng, nhân viên kho, quản lý. |
| MOD-03 | Module danh mục sản phẩm | Hiển thị danh sách sản phẩm, chi tiết sản phẩm. |
| MOD-04 | Module giỏ hàng | Thêm, sửa số lượng, xóa sản phẩm trong giỏ hàng. |
| MOD-05 | Module đơn hàng | Tạo đơn hàng, lưu thông tin đơn hàng, theo dõi trạng thái cơ bản của đơn hàng. |
| MOD-06 | Module thanh toán | Xử lý thanh toán đơn hàng, tích hợp cổng thanh toán nếu có. |
| MOD-07 | Module quản trị sản phẩm | Cho phép nhân viên kho thêm, sửa, xóa sản phẩm. |
| MOD-08 | Module thống kê doanh thu | Cho phép quản lý xem doanh thu theo khoảng thời gian. |
| MOD-09 | Module quản lý nhân viên và quyền | Cho phép quản lý cấp quyền cho nhân viên khác. |
| MOD-10 | Module bảo mật và giám sát | Ghi log, kiểm tra truy cập trái phép, hỗ trợ giám sát lỗi và hiệu năng. |

## 7. Điểm mơ hồ và giả định hợp lý

| Mã | Điểm còn mơ hồ | Ảnh hưởng | Giả định hợp lý đề xuất |
|---|---|---|---|
| AMB-01 | Chưa nêu rõ hệ thống bán những loại sản phẩm nào ngoài điện thoại và laptop. | Ảnh hưởng đến thiết kế danh mục sản phẩm. | Giai đoạn đầu chỉ quản lý các sản phẩm thiết bị điện tử cơ bản, bao gồm điện thoại và laptop. |
| AMB-02 | Chưa nêu rõ hình thức thanh toán. | Ảnh hưởng đến tích hợp cổng thanh toán. | Hệ thống hỗ trợ tạo đơn hàng và thanh toán online ở mức cơ bản; chi tiết cổng thanh toán sẽ xác định sau. |
| AMB-03 | Chưa nêu rõ khách hàng có được mua hàng khi chưa đăng nhập không. | Ảnh hưởng đến luồng mua hàng. | Khách hàng bắt buộc phải đăng ký và đăng nhập trước khi thanh toán. |
| AMB-04 | Chưa nêu rõ các trường thông tin sản phẩm. | Ảnh hưởng đến thiết kế cơ sở dữ liệu. | Sản phẩm gồm các thông tin cơ bản: tên, mô tả, giá, hình ảnh, số lượng tồn kho, loại sản phẩm. |
| AMB-05 | Chưa nêu rõ quyền của quản lý có được quản lý sản phẩm không. | Ảnh hưởng đến phân quyền Admin. | Quản lý có quyền cao hơn nhân viên kho, có thể xem dữ liệu quản trị, thống kê và phân quyền; quyền quản lý sản phẩm có thể được cấp nếu cần. |
| AMB-06 | Chưa nêu rõ có vai trò Admin cao nhất hay không. | Ảnh hưởng đến vận hành hệ thống. | Có tài khoản quản trị hệ thống phục vụ cấu hình kỹ thuật, nhưng không tập trung vào nghiệp vụ bán hàng trong phạm vi đồ án. |
| AMB-07 | Chưa nêu rõ báo cáo doanh thu gồm những chỉ số nào. | Ảnh hưởng đến module thống kê. | Báo cáo doanh thu ban đầu gồm tổng doanh thu theo ngày, tháng hoặc khoảng thời gian. |
| AMB-08 | Chưa nêu rõ quy mô "hàng chục ngàn người truy cập cùng lúc" là con số cụ thể bao nhiêu. | Ảnh hưởng đến thiết kế hiệu năng và kiểm thử tải. | Đồ án ghi nhận đây là yêu cầu khả năng mở rộng; chỉ tiêu cụ thể sẽ được xác định trong giai đoạn thiết kế chi tiết. |
| AMB-09 | Chưa nêu rõ chính sách bảo mật dữ liệu khách hàng. | Ảnh hưởng đến yêu cầu bảo mật. | Hệ thống áp dụng các nguyên tắc cơ bản: mã hóa mật khẩu, HTTPS, phân quyền, không cho truy cập trái phép dữ liệu cá nhân. |
| AMB-10 | Chưa nêu rõ quy trình xử lý đơn hàng sau thanh toán. | Ảnh hưởng đến nghiệp vụ hậu cần. | Phạm vi hiện tại chỉ bao gồm tạo đơn hàng và thanh toán; xử lý giao hàng, đổi trả chưa thuộc phạm vi chính của đề bài. |

## 8. Kết luận phạm vi hệ thống

| Nội dung | Phạm vi đề xuất |
|---|---|
| Đối tượng sử dụng chính | Khách hàng, nhân viên kho, quản lý. |
| Chức năng khách hàng | Xem sản phẩm, đăng ký, đăng nhập, quản lý giỏ hàng, tạo đơn hàng, thanh toán. |
| Chức năng nhân viên kho | Quản lý thông tin sản phẩm. |
| Chức năng quản lý | Xem thống kê doanh thu, quản lý và cấp quyền nhân viên. |
| Trọng tâm kỹ thuật | Bảo mật, phân quyền, hiệu năng API, khả năng mở rộng cơ sở dữ liệu. |
| Ngoài phạm vi tạm thời | Giao hàng chi tiết, đổi trả, khuyến mãi phức tạp, chăm sóc khách hàng, hệ thống CRM, kế toán chuyên sâu. |

