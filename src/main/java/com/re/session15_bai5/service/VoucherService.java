package com.re.session15_bai5.service;

import com.re.session15_bai5.model.UserVoucher;
import com.re.session15_bai5.model.Voucher;
import com.re.session15_bai5.repository.UserVoucherRepository;
import com.re.session15_bai5.repository.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {
    @Autowired
    private VoucherRepository voucherRepository;
    @Autowired
    private UserVoucherRepository userVoucherRepository;

    public void applyVoucher(Long userId, String code) {
        Voucher voucher = voucherRepository.findByCodeForUpdate(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));


        if (!"ACTIVE".equals(voucher.getStatus()) || voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn hoặc không khả dụng");
        }


        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Mã giảm giá đã hết lượt sử dụng");
        }


        boolean used = userVoucherRepository.existsByUserIdAndVoucherId(userId, voucher.getId());
        if (used) {
            throw new RuntimeException("Bạn đã sử dụng mã này rồi");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);
        voucherRepository.save(voucher);

        UserVoucher uv = new UserVoucher();
        uv.setUserId(userId);
        uv.setVoucherId(voucher.getId());
        uv.setAppliedDate(LocalDateTime.now());
        userVoucherRepository.save(uv);
    }
}
