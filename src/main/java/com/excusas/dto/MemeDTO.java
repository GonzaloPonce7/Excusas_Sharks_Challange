package com.excusas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemeDTO {
    private Long id;
    private String texto;
    private String url;
    private Long roleId;
    private String tags;
}
