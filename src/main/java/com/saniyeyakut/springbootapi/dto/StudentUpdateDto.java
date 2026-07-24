
package com.saniyeyakut.springbootapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
        import lombok.Data;

@Data
@Schema(description = "Öğrenci bilgilerini güncellemek için kullanılan DTO")
public class StudentUpdateDto {

    @NotBlank(message = "Ad boş bırakılamaz")
    private String ad;

    @NotBlank(message = "Soyad boş bırakılamaz")
    private String soyad;

    @Email(message = "Geçerli bir e-posta giriniz")
    private String email;

    @NotNull(message = "Yaş boş olamaz")
    @Min(value = 18, message = "Yaş en az 18 olmalıdır")
    private Integer yas;

    @NotBlank(message = "Bölüm boş bırakılamaz")
    private String bolum;

    @NotBlank(message = "En sevdiği ders boş bırakılamaz")
    private String enSevdigiDers;

    @NotNull(message = "AGNO boş olamaz")
    @Min(value = 0, message = "AGNO 0'dan küçük olamaz")
    @Max(value = 4, message = "AGNO 4'ten büyük olamaz")
    private Double agno;

    @NotBlank(message = "Öğrenci numarası boş bırakılamaz")
    private String ogrenciNo;
}