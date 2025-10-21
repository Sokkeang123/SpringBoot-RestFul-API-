package org.example.istdemorestfullapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
//    private String uuid;
    private Integer id;
    private String name;
    private String gender;
    private String placeOfBirth;
}
