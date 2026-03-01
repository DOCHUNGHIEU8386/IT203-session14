import java.util.*;


abstract class Person {
    protected String id;
    protected String name;
    protected int age;

    public Person(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public abstract void displayInfo();
}

class Patient extends Person implements Comparable<Patient> {

    private String phone;

    public Patient(String id, String name, int age, String phone) {
        super(id, name, age);
        this.phone = phone;
    }

    public String getPhone() { return phone; }

    @Override
    public int compareTo(Patient o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public void displayInfo() {
        System.out.println(id + " - " + name + " - " + age + " - " + phone);
    }
}

class MedicalRecord {

    private String recordId;
    private String diagnosis;
    private String date;

    public MedicalRecord(String recordId, String diagnosis, String date) {
        this.recordId = recordId;
        this.diagnosis = diagnosis;
        this.date = date;
    }

    public String getRecordId() { return recordId; }
    public String getDiagnosis() { return diagnosis; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return recordId + " - " + diagnosis + " - " + date;
    }
}

interface Manageable<T> {
    void add(T t);
    void update(String id);
    void delete(String id);
    void displayAll();
}

class PatientService implements Manageable<Patient> {

    private Set<Patient> patients = new HashSet<>();
    private Map<String, List<MedicalRecord>> recordMap = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void add(Patient p) {
        for (Patient patient : patients) {
            if (patient.getId().equals(p.getId())) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }
        patients.add(p);
        System.out.println("Thêm thành công.");
    }

    @Override
    public void update(String id) {
        Patient found = null;

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                found = p;
                break;
            }
        }

        if (found == null) {
            System.out.println("Không tìm thấy bệnh nhân.");
            return;
        }

        patients.remove(found);

        System.out.print("Tên mới: ");
        String name = scanner.nextLine();
        System.out.print("Tuổi mới: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Phone mới: ");
        String phone = scanner.nextLine();

        patients.add(new Patient(id, name, age, phone));
        System.out.println("Cập nhật thành công.");
    }

    @Override
    public void delete(String id) {
        patients.removeIf(p -> p.getId().equals(id));
        recordMap.remove(id);
        System.out.println("Đã xóa bệnh nhân và hồ sơ.");
    }

    @Override
    public void displayAll() {
        if (patients.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        List<Patient> list = new ArrayList<>(patients);
        Collections.sort(list); // theo tên (Comparable)
        list.forEach(Patient::displayInfo);
    }

    public void addRecord(String patientId) {
        if (!recordMap.containsKey(patientId)) {
            recordMap.put(patientId, new ArrayList<>());
        }

        System.out.print("Mã hồ sơ: ");
        String rid = scanner.nextLine();
        System.out.print("Chẩn đoán: ");
        String diagnosis = scanner.nextLine();
        System.out.print("Ngày khám: ");
        String date = scanner.nextLine();

        recordMap.get(patientId).add(new MedicalRecord(rid, diagnosis, date));
        System.out.println("Thêm hồ sơ thành công.");
    }

    public void viewRecords(String patientId) {
        List<MedicalRecord> list = recordMap.get(patientId);

        if (list == null || list.isEmpty()) {
            System.out.println("Không có hồ sơ.");
            return;
        }

        list.forEach(System.out::println);
    }

    public void searchByName(String keyword) {
        patients.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .forEach(Patient::displayInfo);
    }

    public void sortByAge() {
        List<Patient> list = new ArrayList<>(patients);
        list.sort(Comparator.comparingInt(Patient::getAge));
        list.forEach(Patient::displayInfo);
    }

    public void sortById() {
        List<Patient> list = new ArrayList<>(patients);
        list.sort(Comparator.comparing(Patient::getId));
        list.forEach(Patient::displayInfo);
    }
}

public class btth {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PatientService service = new PatientService();
        int choice;

        do {
            System.out.println("\n========= QUẢN LÝ PHÒNG KHÁM =========");
            System.out.println("1. Thêm bệnh nhân");
            System.out.println("2. Cập nhật bệnh nhân");
            System.out.println("3. Xóa bệnh nhân");
            System.out.println("4. Hiển thị danh sách bệnh nhân");
            System.out.println("5. Thêm hồ sơ khám bệnh");
            System.out.println("6. Xem hồ sơ theo bệnh nhân");
            System.out.println("7. Tìm bệnh nhân theo tên");
            System.out.println("8. Sắp xếp theo tuổi");
            System.out.println("9. Sắp xếp theo ID");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(scanner.nextLine());
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();
                    service.add(new Patient(id, name, age, phone));
                    break;

                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
            }

        } while (choice != 0);
    }
}