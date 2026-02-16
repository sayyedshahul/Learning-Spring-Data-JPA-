package com.shahulsayyed.hospitalmanagement.dto;

import com.shahulsayyed.hospitalmanagement.entity.BloodGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupResponseDto {
    private BloodGroup bloodGroup;
    private Long count;
}
