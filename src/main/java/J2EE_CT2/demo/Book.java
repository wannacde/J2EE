package J2EE_CT2.demo;

public class Book {
    private String tenSach;
    private String maSach;
    private String tacGia;

    // Constructors
    public Book() {}

    public Book(String tenSach, String maSach, String tacGia) {
        this.tenSach = tenSach;
        this.maSach = maSach;
        this.tacGia = tacGia;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }
}