package baitap;

public class SinhVien extends Person {
    private String maSV;
    private double diemTB;

    public SinhVien(String hoTen, String diaChi, int namSinh, String maSV, double diemTB) {
        super(hoTen, diaChi, namSinh);
        this.maSV = maSV;
        this.diemTB = diemTB;
    }

    @Override
    public String getLoai() {
        return "Sinh vien";
    }

    @Override
    public void inThongTin() {
        super.inThongTin();
        System.out.println();
    }
}
