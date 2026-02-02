package J2EE_CT2.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    private final List<String> categories = Arrays.asList("laptop", "điện thoại");

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        return "products";
    }

    @PostMapping
    public String addProduct(@Valid @ModelAttribute Product product, 
                           BindingResult bindingResult, 
                           @RequestParam("imageFile") MultipartFile imageFile,
                           Model model, 
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categories);
            return "products";
        }
        
        // Xử lý upload hình ảnh
        if (!imageFile.isEmpty()) {
            String fileName = saveImage(imageFile);
            if (fileName != null) {
                product.setHinhAnh(fileName);
            }
        }
        
        try {
            productService.addProduct(product);
            redirectAttributes.addFlashAttribute("successMessage", "Thêm sản phẩm thành công!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Mã sản phẩm đã tồn tại!");
        }
        return "redirect:/products";
    }

    @GetMapping("/{maSanPham}/edit")
    public String editProductForm(@PathVariable String maSanPham, Model model, RedirectAttributes redirectAttributes) {
        var product = productService.getProductByMaSanPham(maSanPham);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categories);
            model.addAttribute("editing", true);
            return "products";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sản phẩm!");
            return "redirect:/products";
        }
    }

    @PostMapping("/{maSanPham}")
    public String updateProduct(@PathVariable String maSanPham, 
                              @Valid @ModelAttribute Product product, 
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categories);
            model.addAttribute("editing", true);
            return "products";
        }
        
        Product updatedProduct = productService.updateProduct(maSanPham, product);
        if (updatedProduct != null) {
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật sản phẩm thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể cập nhật sản phẩm!");
        }
        return "redirect:/products";
    }

    @PostMapping("/{maSanPham}/delete")
    public String deleteProduct(@PathVariable String maSanPham, RedirectAttributes redirectAttributes) {
        var product = productService.getProductByMaSanPham(maSanPham);
        if (product.isPresent()) {
            productService.deleteProduct(maSanPham);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa sản phẩm thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sản phẩm!");
        }
        return "redirect:/products";
    }
    
    private String saveImage(MultipartFile file) {
        try {
            String uploadDir = "target/classes/static/images/";
            Path uploadPath = Paths.get(uploadDir);
            
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + fileExtension;
            
            if (fileName.length() > 200) {
                fileName = fileName.substring(0, 200);
            }
            
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath);
            
            return fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}