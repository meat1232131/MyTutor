package com.poly.server.buoi2.model.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PhieuGiamGiaRequest {
    private String ma;

    private String ten;

    private Integer soLuong;

    private String loaiGiam;

    private Integer loaiPhieuId;
}
