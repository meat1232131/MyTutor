package com.poly.server.buoi2.controller;

import com.poly.server.buoi2.entity.PhieuGiamGia;
import com.poly.server.buoi2.model.request.PhieuGiamGiaRequest;
import com.poly.server.buoi2.model.response.PhieuGiamGiaResponse;
import com.poly.server.buoi2.service.PhieuGiamGiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/phieu-giam-gia")
public class PhieuGiamGiaController {

    @Autowired
    private PhieuGiamGiaService phieuGiamGiaService;
    @GetMapping
    public List<PhieuGiamGiaResponse> listPhieuGiamGia(){
        return phieuGiamGiaService.getAllPhieuGiamGia();
    }
    @GetMapping("paging")
    public List<PhieuGiamGiaResponse> listPhieuGiamGiaPhanTrang(@RequestParam("pageNo") Integer pageNo
                                                                , @RequestParam(value = "pageSize",defaultValue = "5") Integer pageSize){
        return phieuGiamGiaService.getPhieuGiamGiaPaginated(pageNo,pageSize);
    }

    @GetMapping("detail")
    public List<PhieuGiamGiaResponse> detailPhieuGiamGia(@RequestParam Integer id){
        return phieuGiamGiaService.getPhieuGiamGiaDetail(id);
    }
    @PostMapping
    public void addPhieuGiamGia(@RequestBody PhieuGiamGiaRequest phieuGiamGiaRequest){
        phieuGiamGiaService.addPhieuGiamGia(phieuGiamGiaRequest);

    }
    @PutMapping("{id}")
    public void updatePhieuGiamGia(@RequestBody PhieuGiamGiaRequest phieuGiamGiaRequest,@PathVariable("id") Integer id){
        phieuGiamGiaService.updatePhieuGiamGia(phieuGiamGiaRequest,id);
    }
}
