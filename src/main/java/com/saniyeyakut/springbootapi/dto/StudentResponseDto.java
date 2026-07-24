
package com.saniyeyakut.springbootapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Öğrenci bilgilerini kullanıcıya döndürmek için kullanılan DTO")
public class StudentResponseDto {

    private Long id;
    private String ad;
    private String soyad;
    private String email;
    private Integer yas;
    private String bolum;
    private String enSevdigiDers;
    private Double agno;
    private String ogrenciNo;
}