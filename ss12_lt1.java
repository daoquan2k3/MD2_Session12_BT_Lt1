package ss12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ss12_lt1 {
    public static class Product {
        private int id;
        private String productName;
        private float price;
        private String category;
        private int quantity;
        private static int AUTO_ID = 1;

        public Product() {
            this.id = AUTO_ID++;
        }

        public Product(int id, String productName, float price, String category, int quantity) {
            this.id = AUTO_ID++;
            this.productName = productName;
            this.price = price;
            this.category = category;
            this.quantity = quantity;

        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public float getPrice() {
            return price;
        }

        public void setPrice(float price) {
            this.price = price;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public void inputData(Scanner sc, List<Product> existingProducts) {
            this.productName = inputProductName(sc, existingProducts);
            this.price = inputPrice(sc);
            this.category = inputCategory(sc);
            this.quantity = inputQuantity(sc);
        }
        //Hàm nhập tên sản phẩm
        private String inputProductName(Scanner sc, List<Product> existingProducts) {
            while (true) {
                System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
                String name = sc.nextLine().trim();
                if (name.length() < 10 || name.length() > 50) {
                    System.err.println("Lỗi: Tên phải từ 10 đến 50 ký tự!");
                    continue;
                }
                boolean isDuplicate = false;
                for (Product p : existingProducts) {
                    if (p.getProductName() != null && p.getProductName().equalsIgnoreCase(name)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate) {
                    System.err.println("Lỗi: Tên sản phẩm đã tồn tại!");
                } else {
                    return name;
                }
            }
        }

        //Hàm nhập giá
        private float inputPrice(Scanner sc) {
            while (true) {
                try {
                    System.out.print("Nhập giá sản phẩm (> 0): ");
                    float price = Float.parseFloat(sc.nextLine());
                    if (price > 0) return price;
                    System.err.println("Lỗi: Giá phải lớn hơn 0!");
                } catch (NumberFormatException e) {
                    System.err.println("Lỗi: Vui lòng nhập số thực hợp lệ!");
                }
            }
        }

        //Hàm nhập danh mục
        private String inputCategory(Scanner sc) {
            while (true) {
                System.out.print("Nhập danh mục (tối đa 200 ký tự): ");
                String cat = sc.nextLine().trim();
                if (!cat.isEmpty() && cat.length() <= 200) return cat;
                System.err.println("Lỗi: Danh mục không được để trống và tối đa 200 ký tự!");
            }
        }

        //Hàm nhập số lượng
        private int inputQuantity(Scanner sc) {
            while (true) {
                try {
                    System.out.print("Nhập số lượng (>= 0): ");
                    int quantity = Integer.parseInt(sc.nextLine());
                    if (quantity >= 0) return quantity;
                    System.err.println("Lỗi: Số lượng không được âm!");
                } catch (NumberFormatException e) {
                    System.err.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
                }
            }
        }

        @Override
        public String toString() {
            return "Product [id=" + id + ", productName=" + productName + ", price=" + price
                    + ", category=" + category + ", quantity=" + quantity + "]";
        }
    }

    public static class ProductBusiness {
        List<Product> products = new ArrayList<Product>();

        //Thêm sản phẩm
        public void addProduct(Scanner sc) {
            Product newProduct = new Product();
            newProduct.inputData(sc, products);
            products.add(newProduct);
            System.out.println("Thêm sản phẩm thành công!");
        }

        //Hiển thị danh sách
        public void displayProducts() {
            if (products.isEmpty()) {
                System.out.println("Danh sách trống.");
                return;
            }
            products.forEach(System.out::println);
        }

        //cập nhật theo ID
        public void updateProduct(Scanner sc) {
            System.out.print("Nhập ID cần sửa: ");
            int id = Integer.parseInt(sc.nextLine());
            Product found = findById(id);

            if (found != null) {
                System.out.println("Nhập thông tin mới:");
                found.inputData(sc,  products);
                System.out.println("Cập nhật thành công!");
            } else {
                System.out.println("Không tìm thấy mã sản phẩm " + id);
            }
        }

        //xóa theo ID
        public void deleteProduct(Scanner sc) {
            System.out.print("Nhập ID cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean removed = products.removeIf(p -> p.getId() == id);

            if (removed) {
                System.out.println("Xóa thành công!");
            } else {
                System.out.println("Không tìm thấy mã sản phẩm để xóa.");
            }
        }

        //tìm kiếm theo tên gần đúng
        public void searchByName(Scanner sc) {
            System.out.print("Nhập từ khóa tìm kiếm: ");
            String keyword = sc.nextLine().toLowerCase();
            boolean found = false;
            for (Product p : products) {
                if (p.getProductName().toLowerCase().contains(keyword)) {
                    System.out.println(p);
                    found = true;
                }
            }
            if (!found) System.out.println("Không tìm thấy sản phẩm nào.");
        }

        //sắp xếp theo giá tăng dần

        public void sortByPriceAsc() {
            int n = products.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (products.get(j).getPrice() > products.get(j + 1).getPrice()) {
                        Product temp = products.get(j);
                        products.set(j, products.get(j + 1));
                        products.set(j + 1, temp);
                    }
                }
            }
            System.out.println("Đã sắp xếp theo giá tăng dần bằng vòng lặp.");
        }

        //sắp xếp theo số lượng giảm dần
        public void sortByQuantityDesc() {
            int n = products.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (products.get(j).getQuantity() < products.get(j + 1).getQuantity()) {
                        Product temp = products.get(j);
                        products.set(j, products.get(j + 1));
                        products.set(j + 1, temp);
                    }
                }
            }
            System.out.println("Đã sắp xếp theo số lượng giảm dần bằng vòng lặp.");
        }

        private Product findById(int id) {
            return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        ProductBusiness pb = new ProductBusiness();
        while (true) {
            System.out.println("********************* QUẢN LÝ SẢN PHẨM **********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã");
            System.out.println("4. Xóa sản phẩm theo mã");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Sắp xếp sản phẩm theo số lượng giảm dần");
            System.out.println("8. Thoát");
            System.out.println("*************************************************************");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    pb.addProduct(sc);
                    break;
                case 2:
                    pb.displayProducts();
                    break;
                case 3:
                    pb.updateProduct(sc);
                    break;
                case 4:
                    pb.deleteProduct(sc);
                    break;
                case 5:
                    pb.searchByName(sc);
                    break;
                case 6:
                    pb.sortByPriceAsc();
                    break;
                case 7:
                    pb.sortByQuantityDesc();
                    break;
                case 8:
                    System.exit(0);
                default:
                    break;
            }
        }
    }
}
