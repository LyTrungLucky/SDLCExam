// Purpose: JPA entity representing a student.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ho ten khong duoc de trong")
    @Size(max = 255, message = "Ho ten toi da 255 ky tu")
    @Column(nullable = false, length = 255)
    private String hoTen;

    @NotNull(message = "Ngay sinh khong duoc de trong")
    @Column(nullable = false)
    private LocalDate ngaySinh;

    @NotBlank(message = "CCCD khong duoc de trong")
    @Pattern(regexp = "^\\d{12}$", message = "CCCD phai la 12 ky tu so")
    @Column(nullable = false, unique = true, length = 12)
    private String cccd;

    @NotNull(message = "Gioi tinh khong duoc de trong")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GioiTinh gioiTinh;

    public Student() {}

    public Student(String hoTen, LocalDate ngaySinh, String cccd, GioiTinh gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.cccd = cccd;
        this.gioiTinh = gioiTinh;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }

    public GioiTinh getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(GioiTinh gioiTinh) { this.gioiTinh = gioiTinh; }
}
