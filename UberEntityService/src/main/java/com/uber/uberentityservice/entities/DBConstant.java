package com.uber.uberentityservice.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DBConstant extends BaseModel{
    @Column(unique = true, nullable = false)
    private String name;

    @Column(nullable = false)
    private String value;
}
