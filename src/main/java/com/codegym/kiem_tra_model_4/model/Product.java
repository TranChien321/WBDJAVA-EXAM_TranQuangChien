package com.codegym.kiem_tra_model_4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 5, max = 50, message = "Tên sản phẩm phải từ 5-50 ký tự")
    private String name;

    @NotNull(message = "Giá không được để trống")
    @Min(value = 100000, message = "Giá khởi điểm tối thiểu là 100.000 VND")
    private Double price;

    @NotNull(message = "Tình trạng không được để trống")
    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "id_loai_sp")
    @NotNull(message = "Phải chọn loại sản phẩm")
    private Category category;
}
