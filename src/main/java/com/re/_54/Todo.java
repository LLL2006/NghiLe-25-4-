package com.re._54;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nội dung công việc không được để trống")
    private String content;

    @FutureOrPresent(message = "Hạn chót không được là ngày trong quá khứ")
    private LocalDate dueDate;

    private String status = "PENDING";
    private String priority = "MEDIUM";
}

