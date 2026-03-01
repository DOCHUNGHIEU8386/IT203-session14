import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class bai2 {

    public static void main(String[] args) {

        Map<String, String> drugList = new HashMap<>();

        drugList.put("T01", "Paracetamol");
        drugList.put("T02", "Ibuprofen");
        drugList.put("T03", "Amoxicillin");
        drugList.put("T04", "Aspirin");
        drugList.put("T05", "Vitamin C");

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã thuốc: ");
        String code = sc.nextLine();

        if (drugList.containsKey(code)) {
            System.out.println("Tên thuốc: " + drugList.get(code));
        } else {
            System.out.println("Thuốc không tồn tại.");
        }

        sc.close();
    }
}