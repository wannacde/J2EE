package J2EE_CT2.demo;

import jakarta.validation.constraints.*;

public class Product {
    private String maSanPham;
    
    @NotBlank(message = "Tên sản phẩm không được trống")
    private String tenSanPham;
    
    @NotNull(message = "Giá sản phẩm không được trống")
    @Min(value = 1, message = "Giá sản phẩm phải từ 1 đến 9999999")
    @Max(value = 9999999, message = "Giá sản phẩm phải từ 1 đến 9999999")
    private Double gia;
    
    @Size(max = 200, message = "Tên hình ảnh không quá 200 ký tự")
    private String hinhAnh;
    
    @NotBlank(message = "Danh mục không được trống")
    private String danhMuc;

    public Product() {}

    public Product(String maSanPham, String tenSanPham, Double gia, String hinhAnh, String danhMuc) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.gia = gia;
        this.hinhAnh = hinhAnh;
        this.danhMuc = danhMuc;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public Double getGia() {
        return gia;
    }

    public void setGia(Double gia) {
        this.gia = gia;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getDanhMuc() {
        return danhMuc;
    }

    public void setDanhMuc(String danhMuc) {
        this.danhMuc = danhMuc;
    }
}