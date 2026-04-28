package com.example.museum.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "artifacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Artifact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên hiện vật không được để trống")
    @Size(min = 5, max = 150, message = "Tên hiện vật phải từ 5 đến 150 ký tự")
    @Column(nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Nguồn gốc không được để trống")
    @Column(nullable = false)
    private String origin;

    @NotNull(message = "Ngày tiếp nhận không được để trống")
    @PastOrPresent(message = "Ngày tiếp nhận không được là ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate date;
}
