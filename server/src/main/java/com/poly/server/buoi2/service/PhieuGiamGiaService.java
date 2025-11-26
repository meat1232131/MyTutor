package com.poly.server.buoi2.service;

import com.poly.server.Buoi1.model.response.CaSiResponse;
import com.poly.server.buoi2.entity.LoaiPhieuGiamGia;
import com.poly.server.buoi2.entity.PhieuGiamGia;
import com.poly.server.buoi2.model.request.PhieuGiamGiaRequest;
import com.poly.server.buoi2.model.response.PhieuGiamGiaResponse;
import com.poly.server.buoi2.repository.LoaiPhieuGiamGiaRepository;
import com.poly.server.buoi2.repository.PhieuGiamGiaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhieuGiamGiaService {
    @Autowired
    private PhieuGiamGiaRepository phieuGiamGiaRepository;
    @Autowired
    private LoaiPhieuGiamGiaRepository LoaiPhieuGiamGiaRepository;

    public List<PhieuGiamGiaResponse> getAllPhieuGiamGia() {
        return phieuGiamGiaRepository.hienthidanhsachphieugiamgia();
    }

    public List<PhieuGiamGiaResponse> getPhieuGiamGiaDetail(Integer id) {
        return phieuGiamGiaRepository.detailphieugiamgia(id);
    }

    public List<PhieuGiamGiaResponse> getPhieuGiamGiaPaginated(Integer pageNo, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNo,pageSize);
        return phieuGiamGiaRepository.phantrangphieugiamgia(pageable);
    }
 public void deletePhieuGiamGia(Integer id) {
        phieuGiamGiaRepository.deleteById(id);
 }
 public void addPhieuGiamGia(PhieuGiamGiaRequest phieuGiamGiaRequest) {
     PhieuGiamGia phieuGiamGia = new PhieuGiamGia();
     BeanUtils.copyProperties(phieuGiamGiaRequest,phieuGiamGia);
     LoaiPhieuGiamGia loaiPhieuGiamGia = LoaiPhieuGiamGiaRepository.findById(phieuGiamGiaRequest.getLoaiPhieuId()).orElse(null);
    phieuGiamGia.setLoaiPhieu(loaiPhieuGiamGia);
        phieuGiamGiaRepository.save(phieuGiamGia);
    }
    public void updatePhieuGiamGia(PhieuGiamGiaRequest phieuGiamGiaRequest, Integer idCanUpdate) {
        PhieuGiamGia phieuGiamGia = phieuGiamGiaRepository.findById(idCanUpdate).get();
        BeanUtils.copyProperties(phieuGiamGiaRequest,phieuGiamGia);
        LoaiPhieuGiamGia loaiPhieuGiamGia = LoaiPhieuGiamGiaRepository.findById(phieuGiamGiaRequest.getLoaiPhieuId()).orElse(null);
        phieuGiamGia.setLoaiPhieu(loaiPhieuGiamGia);
        phieuGiamGiaRepository.save(phieuGiamGia);
    }

}
