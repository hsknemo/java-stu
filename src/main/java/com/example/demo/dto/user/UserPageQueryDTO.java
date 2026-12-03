package com.example.demo.dto.user;

import javax.validation.constraints.Min;

public class UserPageQueryDTO {
    @Min(value = 1, message = "页码不能小于1")
    private Long pageNum = 1L;

    @Min(value = 1, message = "每页条数不能小于0")
    private Long pageSize = 0L;

    private String name;

    private String phone;

    public String getName() {
        return this.name;
    }

    public Long getPageNum() {
        return this.pageNum;
    }

    public Long getPageSize() {
        return this.pageSize;
    }
}
