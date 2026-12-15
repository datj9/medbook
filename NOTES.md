# NOTES

Insights in my own words. One heading per milestone.

## M0
1. Một record Patient(String name, LocalDate dob) tự sinh ra những gì?
- Sinh ra một object.
- Thực tế: nó sinh ra một class, các property trong đó là final.
2. Khi thêm case thứ 4 vào một sealed interface, switch sẽ báo lỗi gì, và báo ở dòng nào?
- Nó sẽ báo case này chưa được xử lý. và tôi đoán là nó báo ngay chỗ seal interface?
- Thực tế: switch báo là case chưa được xử lý. báo lỗi ở switch.
- Kết quả chạy: [ERROR] /Users/dat/Documents/export/docs/courses/medbook/labs/java-bridge/src/main/java/com/medbook/bridge/Result.java:[6,5] class is not allowed to extend sealed class: com.medbook.bridge.Result (as it is not listed in its 'permits' clause)
- [ERROR] /Users/dat/Documents/export/docs/courses/medbook/labs/java-bridge/src/main/java/com/medbook/bridge/Result.java:[11,16] the switch expression does not cover all possible input values
3. Optional khác T | undefined trong TypeScript ở điểm nào?
- Optional là có cho phép null?

### Bước 3: race condition (RaceLab.java)
Đã đo: 100 task x 1000 lần `counter++`, kỳ vọng 100000.

| Kiểu `counter` | 5 lần chạy |
| --- | --- |
| `static int` | 29661, 28365, 32010, 28700, 25419 |
| `static AtomicInteger` + `incrementAndGet()` | 100000 x 5 |
| `static volatile int` + `counter++` | 23125, 26480, 29755, 47455, 28765|

Sơ đồ (`docs/diagrams/`): `race-int.svg`, `race-volatile.svg`, `race-cas.svg`, `stop-flag.svg`

4. `static volatile int counter` + `counter++` có ra đúng 100000 không? Vì sao?
- Dự đoán: counter sẽ ra đúng 100000
- Thực tế: không, vì violatile và chỉ int sẽ tạo ra kết quả từ 23k đến 48k. các thread ghi vào cùng biến, khiến giá trị sai lệch, ghi trùng nhau. Cách xử lý là AtomicInteger, khi các thread ghi thì phải compare với giá trị trên RAM để tránh sai lệch.
- volatile chỉ hiệu quả khi 1 thread write, nhiều thread read, các thread read luôn thấy được latest value, tính nguyên tử trong read. CAS sẽ giúp các read thread hoặc write thread đều thấy giá trị latest, tính nguyên tử cả read, write. 

## M1
