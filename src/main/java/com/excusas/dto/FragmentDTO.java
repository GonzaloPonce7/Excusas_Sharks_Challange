package com.excusas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FragmentDTO {
    private Long id;
    private String tipo;
    private String texto;
    private Long roleId;
}
