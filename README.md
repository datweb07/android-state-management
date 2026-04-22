# Android State Management Master (MVVM)

Dự án này để học cách quản lý Trạng thái (State) trong Android, giải quyết triệt để lỗi mất dữ liệu hoặc Crash ứng dụng khi **Xoay màn hình (Configuration Changes)**.

## 1. Vấn đề của "State" trong Android
Khi bạn xoay điện thoại từ dọc sang ngang, Android không đơn thuần là quay cái hình ảnh đi. Hệ điều hành sẽ **tiêu diệt hoàn toàn (Destroy)** `MainActivity` cũ và **tạo lại từ đầu (Recreate)** một `MainActivity` mới.
Hậu quả: Toàn bộ biến số (như `int lesson = 1;`) nằm trong Activity sẽ bị reset về số 0.

## 2. Sự tiến hóa của việc Lưu Trạng Thái (Save State)

### Cách cũ: `onSaveInstanceState`
* **Cách hoạt động:** Nhét dữ liệu vào một cái túi (Bundle) trước khi Activity bị giết, sau đó lấy ra ở `onCreate`.
* **Nhược điểm:** Dễ gây ra lỗi "Spaghetti code" (code rối rắm) nếu ứng dụng lớn, trộn lẫn logic UI và logic lưu trữ. Gây lỗi Crash (ClassCastException) nếu cố gắng lưu trạng thái trực tiếp từ các UI Component như View, Button.

### Cách hiện đại: `ViewModel` + `SavedStateHandle` (Cách dự án này đang dùng)
Theo kiến trúc **Clean Architecture / MVVM**:
1. **Model:** Cấu trúc dữ liệu thuần túy (VD: Thông tin `Player`).
2. **View (Activity/Fragment):** Nó chỉ làm đúng 2 việc: Bắt sự kiện người dùng (Click) và vẽ lại giao diện khi có lệnh.
3. **ViewModel:** Là bộ não. Nó tồn tại **độc lập** với vòng đời của Activity. Khi Activity bị destroy do xoay màn hình, ViewModel vẫn sống ở một vùng nhớ an toàn. Khi Activity mới được tạo lại, nó sẽ tự động kết nối lại với ViewModel cũ.

## 3. Giải thích code trong dự án

* **`SavedStateHandle` trong ScoreViewModel:** Đây là một dạng nâng cấp cực mạnh của `Bundle`. Nó tự động lưu (Save State) vào hệ thống mỗi khi ta dùng hàm `.set()`.
* **`LiveData`:** Là một công cụ quan sát. Ở `MainActivity`, thay vì ta phải chủ động gọi hàm `.setText()` mỗi khi bấm nút, ta cấu hình để UI "lắng nghe" `LiveData`.
    * Khi xoay màn hình xong -> Activity mới được tạo -> Lắng nghe lại `LiveData` -> `LiveData` nhả ra điểm số đang được giữ trong ViewModel -> UI tự động cập nhật đúng điểm số cũ! Không hề có khái niệm Crash!

## 4. Lợi ích cho người mới
* **Tách biệt mối quan tâm (Separation of Concerns):** Giao diện (Activity) không cần biết dữ liệu được lưu bằng cách nào.
* **Chống Crash:** Mọi UI Component (Nút bấm, màu nền) tự động phục hồi từ một luồng dữ liệu chuẩn từ ViewModel, bạn không bao giờ phải ép kiểu (cast) các View thủ công để đọc lại trạng thái nữa.