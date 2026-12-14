// Purpose: DTO for student create/update requests.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.dto;

import com.studentmanagement.model.GioiTinh;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentDTO {

    @NotBlank(message = "Ho ten khong duoc de trong")
    @Size(max = 255, message = "Ho ten toi da 255 ky tu")
    private String hoTen;

    @NotNull(message = "Ngay sinh khong duoc de trong")
    private LocalDate ngaySinh;

    @NotBlank(message = "CCCD khong duoc de trong")
    @Pattern(regexp = "^\\d{12}$", message = "CCCD phai la 12 ky tu so")
    private String cccd;

    @NotNull(message = "Gioi tinh khong duoc de trong")
    private GioiTinh gioiTinh;

    public StudentDTO() {}

    public StudentDTO(String hoTen, LocalDate ngaySinh, String cccd, GioiTinh gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.cccd = cccd;
        this.gioiTinh = gioiTinh;
    }

    // Getters and setters
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }

    public GioiTinh getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(GioiTinh gioiTinh) { this.gioiTinh = gioiTinh; }
}
