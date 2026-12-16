package com.edge.demo.unit;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.*;


@Table("tb_unit")
public class Unit {
    // The @Id annotation indicates that this field
    // is the primary key column
    @Id
    private long id;

    @Column("short_name")
    private String short_name;

    @Column("long_name")
    private String long_name;

    @Column("description")
    @Embedded.Nullable
    private String description;

    
    // Constructor
    public Unit(long id, String short_name, String long_name, String description) {
        this.id = id;
        this.short_name = short_name;
        this.long_name = long_name;
        this.description = description;
    }

    // Getters and Setters
    public String getShort_name() {
        return short_name;
    }

    public void setShort_name(String short_name) {
        this.short_name = short_name;
    }

    public String getLong_name() {
        return long_name;
    }

    public void setLong_name(String long_name) {
        this.long_name = long_name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Unit [id=" + id + ", short_name=" + short_name + ", long_name=" + long_name + ", description="
                + description + "]";
    }
    
}