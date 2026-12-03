package com.example.demo.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserListVO {

    private Long id;

    private String userName;

    private String phone;

    private LocalDateTime createDate;

    private String className;

    private String classesMaster;
}
