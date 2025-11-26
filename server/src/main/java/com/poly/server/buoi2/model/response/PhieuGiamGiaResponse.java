package com.poly.server.buoi2.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PhieuGiamGiaResponse {
    private String maPhieu;
    private String tenPhieu;
    private Integer soLuong;
    private String loai;
    private String maLoaiPhieu;
    private String tenLoaiPhieu;

}
