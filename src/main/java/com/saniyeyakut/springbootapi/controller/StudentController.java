package com.saniyeyakut.springbootapi.controller;
import com.saniyeyakut.springbootapi.entity.Student;
import com.saniyeyakut.springbootapi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@Tag(name = "Student Management", description = "APIs for Student Management")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    @Operation(
            summary = "Tüm Öğrencileri Listele",
            description = "Veritabanında kayıtlı tüm öğrencilerin listesini döndürür. Sayfalama veya filtreleme yapılmaz, tüm kayıtlar getirilir."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Başarıyla öğrenci listesi alındı",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Sunucu hatası - Veritabanına bağlantı sağlanamadı"
            )
    })
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }


    @GetMapping("/students/{id}")
    @Operation(
            summary = "Öğrenciyi ID ile Getir",
            description = "Verilen ID'ye göre belirli bir öğrenci kaydını veritabanından getirir. Eğer öğrenci bulunamazsa hata döndürür."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Öğrenci başarıyla bulundu",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Hatalı istek - ID formatı yanlış"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Öğrenci bulunamadı - Verilen ID ile eşleşen kayıt yok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Sunucu hatası"
            )
    })
    public Student getStudentById(
            @Parameter(
                    description = "Öğrenci ID'si (sayısal değer)",
                    example = "1",
                    required = true
            ) @PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/students/{id}")
    @Operation(
            summary = "Öğrenci Kaydını Sil",
            description = "Verilen ID'ye göre öğrenci kaydını veritabanından kalıcı olarak siler. Silme işlemi geri alınamaz."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Öğrenci başarıyla silindi (içerik yok)"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Hatalı istek - ID formatı yanlış"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Öğrenci bulunamadı - Silinecek kayıt yok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Sunucu hatası - Silme işlemi başarısız"
            )
    })
    public void deleteStudent(
            @Parameter(
                    description = "Silinecek öğrencinin ID'si",
                    example = "1",
                    required = true
            ) @PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @PutMapping("/students/{id}")
    @Operation(
            summary = "Öğrenci Bilgisini Güncelle",
            description = "Verilen ID'ye göre öğrenci kaydının tüm alanlarını günceller. Request body'de güncellenmek istenen tüm alanlar gönderilmelidir."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Öğrenci bilgileri başarıyla güncellendi",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Hatalı istek - Validation hatası (ad, soyad, email, yaş, bölüm vb. alanlar boş veya hatalı)"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Öğrenci bulunamadı - Güncellenecek kayıt yok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Sunucu hatası - Güncelleme işlemi başarısız"
            )
    })
    public Student updateStudent(
            @Parameter(
                    description = "Güncellenecek öğrencinin ID'si",
                    example = "1",
                    required = true
            ) @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Güncellenmiş öğrenci bilgileri (tüm alanlar zorunlu)",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ) @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @PostMapping("/students")
    @Operation(
            summary = "Yeni Öğrenci Kaydı Oluştur",
            description = "Veritabanına yeni bir öğrenci kaydı ekler. Ad, soyad, email, yaş, bölüm, sevdiği ders ve AGNO bilgileri zorunludur. Request body'de tüm gerekli alanlar bulunmalıdır."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Öğrenci başarıyla oluşturuldu",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Hatalı istek - Validation hatası: Ad/Soyad boş olamaz, E-mail formatı hatalı, Yaş 18'den küçük olamaz, AGNO 0-4 arası olmalıdır"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Çakışma - Aynı e-mail veya öğrenci numarası zaten kayıtlı"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Sunucu hatası - Kayıt oluşturulamadı"
            )
    })
    public Student saveStudent(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Oluşturulacak yeni öğrenci bilgileri (tüm alanlar zorunlu)",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)

                    )
            ) @Valid @RequestBody Student student) {
        return studentService.saveStudent(student);
    }
}














