package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 *
 * @TableName classes
 */
@TableName(value ="classes")
@Data
public class Classes {
    /**
     *
     */
    @TableId
    private Integer id;

    /**
     * 班级名称
     */
    private String classesName;

    /**
     * 所处级别
     */
    private String classesLevel;

    /**
     * 班级辅导员
     */
    private String classesMaster;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Classes other = (Classes) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getClassesName() == null ? other.getClassesName() == null : this.getClassesName().equals(other.getClassesName()))
                && (this.getClassesLevel() == null ? other.getClassesLevel() == null : this.getClassesLevel().equals(other.getClassesLevel()))
                && (this.getClassesMaster() == null ? other.getClassesMaster() == null : this.getClassesMaster().equals(other.getClassesMaster()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getClassesName() == null) ? 0 : getClassesName().hashCode());
        result = prime * result + ((getClassesLevel() == null) ? 0 : getClassesLevel().hashCode());
        result = prime * result + ((getClassesMaster() == null) ? 0 : getClassesMaster().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", classesName=").append(classesName);
        sb.append(", classesLevel=").append(classesLevel);
        sb.append(", classesMaster=").append(classesMaster);
        sb.append("]");
        return sb.toString();
    }
}