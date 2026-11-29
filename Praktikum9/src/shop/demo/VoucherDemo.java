package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {

    public static void main(String[] args) {
        // Voucher sah: percent 20 (di antara 1 sampai 50)
        Voucher sah = new Voucher.Builder("HEMAT20", 20)
                .minimumPurchase(100_000)
                .description("Diskon 20% belanja minimal 100 ribu")
                .build();
        System.out.println("Voucher sah dibuat: " + sah.getCode()
                + ", diskon " + sah.getPercent() + "%");

        // Voucher tidak sah: percent 70 (lebih dari 50)
        try {
            Voucher tidakSah = new Voucher.Builder("BOHONG70", 70).build();
            System.out.println("Voucher dibuat: " + tidakSah.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Voucher ditolak: " + e.getMessage());
        }
    }
}