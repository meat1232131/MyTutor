package com.poly.server.buoi2.repository;

import com.poly.server.buoi2.entity.LoaiPhieuGiamGia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoaiPhieuGiamGiaRepository extends JpaRepository<LoaiPhieuGiamGia,Integer> {
}
