public class Kha2 {
    public static void main(String[] args) {
        int countString = 20000;
        int countBufferBuilder = 1000000;
        long startString = System.currentTimeMillis();
        String str = "Hello";
        for (int i = 0; i < countString; i++) {
            str += " World";
        }
        long endString = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String (" + countString + " lần): " + (endString - startString) + " ms");
        long startBuilder = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < countBufferBuilder; i++) {
            sb.append(" World");
        }
        long endBuilder = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder (1 triệu lần): " + (endBuilder - startBuilder) + " ms");
        long startBuffer = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 0; i < countBufferBuilder; i++) {
            sbf.append(" World");
        }
        long endBuffer = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer (1 triệu lần): " + (endBuffer - startBuffer) + " ms");
        System.out.println("\nNhận xét:");
        System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới.");
        System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng.");
        System.out.println("- StringBuffer: Tương tự như StringBuilder nhưng an toàn với đa luồng, có thể chậm hơn một chút do đồng bộ hóa.");
    }
}