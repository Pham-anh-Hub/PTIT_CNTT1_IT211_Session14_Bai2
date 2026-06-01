package session14_bai2.ptit_cntt1_it211_session14_bai2;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CSRFController {

    @PostMapping("/auth/register")
    public String register() {
        return "Đăng ký thành công";
    }

    @PostMapping("/auth/login")
    public String login() {
        return "Đăng nhập thành công";
    }

    @GetMapping("/products")
    public String products() {
        return "Danh sách sản phẩm";
    }

    @DeleteMapping("/products/1")
    public String deleteProduct() {
        return "Xóa sản phẩm thành công";
    }
}
