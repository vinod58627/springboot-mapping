package com.sprbt.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentSaveDto {

    private String firName;

    private String lasName;

    private String userEmail;

    private int userAge;

}
