package org.example.ss3_b4_javaservice.controller;


import org.example.ss3_b4_javaservice.model.SinhVien;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public List<SinhVien> getSinhVien() {
        return List.of(
                new SinhVien("SV001", "Nguyễn Văn A", 8.5),
                new SinhVien("SV002", "Trần Thị B", 7.8),
                new SinhVien("SV003", "Lê Văn C", 9.0)
        );
    }
}
