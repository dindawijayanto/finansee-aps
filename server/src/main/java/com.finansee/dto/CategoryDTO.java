package com.finansee.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@NoArgsConstructor
public class CategoryDTO {
    private UUID id;
    private String name;
    private String type; // INCOME / EXPENSE
    private String iconUrl; // Di entity namanya 'icon', mapping di service
}