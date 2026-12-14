# Problem Statement — Quản lý thông tin Sinh viên

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Consumer**: team phát triển, người đánh giá bài tập SDLC
**Review by**: 2026-12-21

## Vấn đề

Cần một hệ thống quản lý thông tin sinh viên cơ bản để lưu trữ, tra cứu và cập nhật dữ liệu sinh viên gồm: Họ và tên, Ngày sinh, CCCD, Giới tính.

## Business Case

- **Ai dùng**: Nhân viên hành chính / giáo vụ của một cơ sở giáo dục nhỏ.
- **Giá trị**: Thay thế việc quản lý bằng giấy tờ hoặc spreadsheet rời rạc; giảm sai sót dữ liệu, tra cứu nhanh.
- **Tiết kiệm**: Thời gian tìm kiếm thông tin sinh viên từ vài phút xuống vài giây.

## Bằng chứng vấn đề tồn tại

- Quản lý thủ công dễ mất dữ liệu, trùng lặp, khó tra cứu.
- Cần một ứng dụng CRUD đơn giản làm ví dụ minh hoạ quy trình SDLC.

## Phạm vi

- CRUD thông tin sinh viên (tạo, đọc, cập nhật, xoá).
- Tìm kiếm theo tên, CCCD.
- Không có xác thực người dùng, không có phân quyền (LITE tier).

## Out of scope

- Quản lý điểm, lịch học, học phí.
- Đăng nhập / phân quyền.
- Triển khai production.
