1. Kiểm tra xem một User có phải là Admin hay không (trả về true/false)

Interface phù hợp: Predicate<User>

Lý do: Bản chất của Predicate là một hàm nhận vào một đối số (ở đây là đối tượng User) và luôn luôn trả về một kết quả logic (true hoặc false). Nó được sinh ra chuyên biệt cho các nghiệp vụ "kiểm tra điều kiện" hoặc "lọc" dữ liệu.

        2. Chuyển đổi một đối tượng User thành một chuỗi String chứa thông tin username

Interface phù hợp: Function<User, String>

Lý do: Function<T, R> hoạt động như một cỗ máy biến đổi. Nó nhận vào một nguyên liệu đầu vào kiểu T (User) và xử lý để trả về một thành phẩm kiểu R (String). Bạn dùng nó khi cần "ánh xạ" (map) hoặc trích xuất dữ liệu từ dạng này sang dạng khác.

3. In thông tin chi tiết của User ra màn hình Console

Interface phù hợp: Consumer<User>

Lý do: Đúng như tên gọi "Người tiêu thụ", Consumer nhận vào một dữ liệu để sử dụng nhưng không trả về bất cứ thứ gì (void). Nó phù hợp cho các tác vụ mang tính chất hành động cuối cùng (side-effects) như in ra màn hình, gửi email, hay ghi log.

        4. Khởi tạo một đối tượng User mới với các giá trị mặc định

Interface phù hợp: Supplier<User>

Lý do: Supplier (Nhà cung cấp) đi ngược lại với Consumer. Nó không yêu cầu bất kỳ đầu vào nào, nhưng mỗi khi được gọi, nó sẽ "cung cấp" trả về cho bạn một đối tượng mới. Nó thường đóng vai trò như một hàm khởi tạo (factory) tạo ra dữ liệu mặc định.