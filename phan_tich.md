# Phân tích logic tính phí vận chuyển

## 1. Lỗi tính phí theo cân nặng

Quy tắc nghiệp vụ yêu cầu:

- 1kg đầu tiên: 50.000 VND.
- Mỗi kg tiếp theo hoặc phân số của kg: thêm 10.000 VND.

Trong mã nguồn ban đầu:

```java
weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
```

Lỗi logic nằm ở `Math.floor(weightKg - 1)`. `Math.floor` làm tròn xuống, trong khi nghiệp vụ yêu cầu phần lẻ của kg cũng phải được tính thành 1kg tiếp theo.

Ví dụ:

- `1.5kg`: phần vượt quá 1kg là `0.5kg`, phải tính thêm `10.000 VND`. Công thức cũ dùng `Math.floor(0.5) = 0`, nên không cộng thêm phí.
- `2.3kg`: phần vượt quá 1kg là `1.3kg`, phải làm tròn lên thành `2` kg tiếp theo, cộng thêm `20.000 VND`. Công thức cũ dùng `Math.floor(1.3) = 1`, chỉ cộng `10.000 VND`.

Công thức đúng nên dùng `Math.ceil(weightKg - 1)`.

## 2. Logic tính phí theo khoảng cách và ngưỡng biên

Quy tắc nghiệp vụ yêu cầu:

- Dưới 10km: không thêm phí khoảng cách.
- Từ 10km đến dưới 50km: thêm 5.000 VND/km.
- Từ 50km trở lên: thêm 4.000 VND/km.

Điều kiện trong mã nguồn:

```java
if (distanceKm < 10) {
    distanceFee = 0;
} else if (distanceKm < 50) {
    distanceFee = distanceKm * 5000;
} else {
    distanceFee = distanceKm * 4000;
}
```

Về mặt ngưỡng biên, cách tách nhánh này phù hợp với quy tắc:

- `9.9km` thuộc nhóm dưới 10km.
- `10km` thuộc nhóm từ 10km đến dưới 50km.
- `49km` thuộc nhóm từ 10km đến dưới 50km.
- `50km` thuộc nhóm từ 50km trở lên.

Nếu hệ thống tính sai tại `49km` hoặc `50km`, cần kiểm thử rõ các giá trị biên để đảm bảo điều kiện không bị viết nhầm thành `<= 50`, `< 49`, hoặc áp dụng sai đơn giá. Với quy tắc hiện tại, `49km` phải tính `49 * 5.000 = 245.000 VND`, còn `50km` phải tính `50 * 4.000 = 200.000 VND`.

## 3. Hướng sửa

- Giữ kiểm tra đầu vào: cân nặng và khoảng cách phải lớn hơn 0.
- Phí cân nặng:
  - Nếu `weightKg <= 1`: `50.000`.
  - Nếu `weightKg > 1`: `50.000 + Math.ceil(weightKg - 1) * 10.000`.
- Phí khoảng cách:
  - Nếu `< 10`: `0`.
  - Nếu `>= 10` và `< 50`: `distanceKm * 5.000`.
  - Nếu `>= 50`: `distanceKm * 4.000`.
