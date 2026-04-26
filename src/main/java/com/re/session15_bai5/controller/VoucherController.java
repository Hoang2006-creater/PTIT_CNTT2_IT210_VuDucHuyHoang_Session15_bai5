package com.re.session15_bai5.controller;

import com.re.session15_bai5.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
@RequestMapping("/voucher")
public class VoucherController {
    @Autowired
    private VoucherService voucherService;

    @PostMapping("/apply")
    public String applyVoucher(@RequestParam String code,
                               Principal principal,
                               Model model) {
        Long userId = Long.valueOf(principal.getName());
        try {
            voucherService.applyVoucher(userId, code);
            model.addAttribute("message", "Áp dụng voucher thành công!");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "cart";
    }
}
