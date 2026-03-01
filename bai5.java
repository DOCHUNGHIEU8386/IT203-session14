import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class EmergencyPatient {
    String name;
    int severity;
    int arrivalTime;

    public EmergencyPatient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return name + " (Mức " + severity + ", đến lúc " + arrivalTime + ")";
    }
}

public class bai5 {

    public static void main(String[] args) {

        Comparator<EmergencyPatient> triageComparator =
                new Comparator<EmergencyPatient>() {
                    @Override
                    public int compare(EmergencyPatient p1, EmergencyPatient p2) {

                        if (p1.severity != p2.severity) {
                            return p1.severity - p2.severity;
                        }

                        return p1.arrivalTime - p2.arrivalTime;
                    }
                };

        Set<EmergencyPatient> emergencyQueue =
                new TreeSet<>(triageComparator);

        emergencyQueue.add(new EmergencyPatient("Bệnh nhân A", 3, 800));
        emergencyQueue.add(new EmergencyPatient("Bệnh nhân B", 1, 815));
        emergencyQueue.add(new EmergencyPatient("Bệnh nhân C", 1, 805));

        System.out.println("Thứ tự xử lý cấp cứu:");
        for (EmergencyPatient p : emergencyQueue) {
            System.out.println(p);
        }
    }
}