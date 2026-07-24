package com.saniyeyakut.springbootapi.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Data
@Schema(
        name = "Student",
        description = "Öğrenci bilgilerini içeren entity sınıfı",
        example = "{\"id\":1,\"ad\":\"Ahmet\",\"soyad\":\"Yılmaz\",\"email\":\"ahmet@example.com\",\"yas\":22,\"bolum\":\"Bilgisayar Mühendisliği\",\"enSevdigiDers\":\"Veri Yapıları\",\"agno\":3.8,\"ogrenciNo\":\"230001\"}"
)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Öğrencinin benzersiz kimliği (otomatik oluşturulur)",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "Ad boş bırakılamaz")
    @Schema(
            description = "Öğrencinin adı",
            example = "Ahmet",
            minLength = 2,
            maxLength = 100
    )
    private String ad;

    @NotBlank(message = "Soyad boş bırakılamaz")
    @Schema(
            description = "Öğrencinin soyadı",
            example = "Yılmaz",
            minLength = 2,
            maxLength = 100
    )
    private String soyad;

    @Email(message = "Geçerli bir e-posta giriniz")
    @Schema(
            description = "Öğrencinin e-posta adresi (geçerli format zorunlu)",
            example = "ahmet@example.com"
    )
    private String email;

    @NotNull(message = "Yaş boş olamaz")
    @Min(value = 18, message = "Yaş en az 18 olmalıdır")
    @Schema(
            description = "Öğrencinin yaşı (minimum 18)",
            example = "22",
            minimum = "18"
    )
    private Integer yas;

    @NotBlank(message = "Bölüm boş bırakılamaz")
    @Schema(
            description = "Öğrencinin okuduğu bölüm adı",
            example = "Bilgisayar Mühendisliği",
            maxLength = 100
    )
    private String bolum;

    @NotBlank(message = "En sevdiği ders boş bırakılamaz")
    @Schema(
            description = "Öğrencinin en sevdiği dersin adı",
            example = "Veri Yapıları",
            maxLength = 100
    )
    private String enSevdigiDers;

    @NotNull(message = "AGNO boş olamaz")
    @Min(value = 0, message = "AGNO 0'dan küçük olamaz")
    @Max(value = 4, message = "AGNO 4'ten büyük olamaz")
    @Schema(
            description = "Akademik Not Ortalaması (0.0 - 4.0 arası)",
            example = "3.8",
            minimum = "0.0",
            maximum = "4.0"
    )
    private Double agno;

    @NotBlank(message = "Öğrenci numarası boş bırakılamaz")
    @Schema(
            description = "Öğrencinin kimlik numarası (benzersiz olmalıdır)",
            example = "230001",
            pattern = "^[0-9]{6}$",
            maxLength = 10
    )
    private String ogrenciNo;
}









































