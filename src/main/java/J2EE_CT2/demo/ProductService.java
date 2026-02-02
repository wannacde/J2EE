package J2EE_CT2.demo;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public ProductService() {
        // Thêm dữ liệu mẫu
        products.add(new Product("SP001", "iPhone 15", 25000000.0, "iphone15.jpg", "điện thoại"));
        products.add(new Product("SP002", "MacBook Pro", 45000000.0, "macbook.jpg", "laptop"));
        nextId = 3;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public void addProduct(Product product) {
        if (getProductByMaSanPham(product.getMaSanPham()).isPresent()) {
            throw new IllegalArgumentException("Mã sản phẩm đã tồn tại");
        }
        if (product.getMaSanPham() == null || product.getMaSanPham().isEmpty()) {
            product.setMaSanPham("SP" + String.format("%03d", nextId++));
        }
        products.add(product);
    }

    public Optional<Product> getProductByMaSanPham(String maSanPham) {
        return products.stream()
                .filter(p -> p.getMaSanPham().equals(maSanPham))
                .findFirst();
    }

    public Product updateProduct(String maSanPham, Product updatedProduct) {
        Optional<Product> existingProduct = getProductByMaSanPham(maSanPham);
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setTenSanPham(updatedProduct.getTenSanPham());
            product.setGia(updatedProduct.getGia());
            product.setHinhAnh(updatedProduct.getHinhAnh());
            product.setDanhMuc(updatedProduct.getDanhMuc());
            return product;
        }
        return null;
    }

    public void deleteProduct(String maSanPham) {
        products.removeIf(p -> p.getMaSanPham().equals(maSanPham));
    }
}