import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class bt3 {

    static class SalaryStats {
        List<Double> salaries = new ArrayList<>();
        double maxSalary = -1;
        double minSalary = 500000001;
        double totalSalary = 0;

        public void resetStats() {
            salaries.clear();
            maxSalary = -1;
            minSalary = 500000001;
            totalSalary = 0;
        }
    }

    public static String getSalaryClassification(double salary) {
        if (salary > 50000000) {
            return "Thu nhập cao";
        } else if (salary >= 15000000) {
            return "Thu nhập khá";
        } else if (salary >= 5000000) {
            return "Thu nhập trung bình";
        } else {
            return "Thu nhập thấp";
        }
    }

    // Hàm xác định phần trăm thưởng
    public static double getBonusPercentage(double salary) {
        if (salary > 100000000) {
            return 0.25; // >100M: 25%
        } else if (salary >= 50000000) {
            return 0.20; // 50M-100M: 20%
        } else if (salary >= 15000000) {
            return 0.15; // 15M-50M: 15%
        } else if (salary >= 5000000) {
            return 0.10; // 5M-15M: 10%
        } else { // 0-5M
            return 0.05; // 5%
        }
    }

    public static void inputSalaries(Scanner scanner, SalaryStats stats) {
        System.out.println("\n************** MENU NHẬP LƯƠNG **************");
        System.out.println("--- Nhập lương nhân viên (Nhập -1 để kết thúc) ---");

        double salary;
        int currentInputCount = 0;

        while (true) {
            System.out.print("Nhập lương nhân viên thứ " + (stats.salaries.size() + 1) + " (VNĐ): ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số.");
                scanner.next();
                continue;
            }

            salary = scanner.nextDouble();

            if (salary == -1) {
                break;
            }

            if (salary < 0 || salary > 500000000) {
                System.out.println("Cảnh báo: Lương phải nằm trong khoảng [0, 500,000,000 VNĐ]. Vui lòng nhập lại.");
                continue;
            }

            String classification = getSalaryClassification(salary);
            System.out.println("=> Phân loại thu nhập: " + classification);

            stats.salaries.add(salary);
            stats.totalSalary += salary;
            stats.maxSalary = Math.max(stats.maxSalary, salary);
            stats.minSalary = Math.min(stats.minSalary, salary);

            currentInputCount++;
        }

        System.out.println("\n--- Tóm tắt phiên nhập điểm vừa rồi ---");
        if (currentInputCount > 0) {
            System.out.println("Đã nhập thành công " + currentInputCount + " mức lương hợp lệ.");
        } else {
            System.out.println("Đã kết thúc nhập lương. Không có dữ liệu mới được thêm vào.");
        }
    }

    public static void displayStats(SalaryStats stats) {
        System.out.println("\n************** MENU HIỂN THỊ THỐNG KÊ **************");
        if (stats.salaries.isEmpty()) {
            System.out.println("Chưa có dữ liệu nhân viên nào được nhập.");
            return;
        }

        int totalEmployees = stats.salaries.size();
        double avgSalary = stats.totalSalary / totalEmployees;

        System.out.println("--- Báo cáo Thống kê Lương Nhân viên ---");
        System.out.println("   * Số nhân viên đã nhập: " + totalEmployees);
        System.out.println("   * Tổng tiền lương: " + String.format("%,.0f", stats.totalSalary) + " VNĐ");
        System.out.println("   * Lương trung bình: " + String.format("%,.2f", avgSalary) + " VNĐ");
        System.out.println("   * Lương cao nhất: " + String.format("%,.0f", stats.maxSalary) + " VNĐ");
        System.out.println("   * Lương thấp nhất: " + String.format("%,.0f", stats.minSalary) + " VNĐ");
    }

    public static void calculateTotalBonus(SalaryStats stats) {
        System.out.println("\n************** MENU TÍNH TIỀN THƯỞNG **************");
        if (stats.salaries.isEmpty()) {
            System.out.println("Chưa có dữ liệu nhân viên nào được nhập để tính thưởng.");
            return;
        }

        double totalBonus = 0;

        System.out.println("--- Phân bổ Tiền thưởng theo Lương ---");
        for (double salary : stats.salaries) {
            double percentage = getBonusPercentage(salary);
            double bonus = salary * percentage;
            totalBonus += bonus;

            System.out.println(String.format("Lương: %,.0f VNĐ | Tỷ lệ thưởng: %.0f%% | Tiền thưởng: %,.0f VNĐ",
                    salary, percentage * 100, bonus));
        }

        System.out.println("\n--- Tổng tiền thưởng toàn bộ nhân viên ---");
        System.out.println("Tổng số tiền thưởng: " + String.format("%,.0f", totalBonus) + " VNĐ");
    }

    // Hàm hiển thị menu chính
    public static void displayMenu() {
        System.out.println("\n***************** MENU NHẬP LƯƠNG ******************");
        System.out.println("1. Nhập lương nhân viên");
        System.out.println("2. Hiển thị thống kê");
        System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
        System.out.println("4. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SalaryStats stats = new SalaryStats();
        int choice;
        boolean running = true;

        while (running) {
            displayMenu();

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        inputSalaries(scanner, stats);
                        break;
                    case 2:
                        displayStats(stats);
                        break;
                    case 3:
                        calculateTotalBonus(stats);
                        break;
                    case 4:
                        running = false;
                        System.out.println("\nCảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn 1, 2, 3 hoặc 4.");
                }
            } else {
                System.out.println("Đầu vào không hợp lệ. Vui lòng nhập một số.");
                scanner.next();
            }
        }
        scanner.close();
    }
}
