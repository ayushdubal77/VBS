package com.vbs.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.EmbeddedTable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class updateDto {
    int id;
    String key;
    String value;
}
