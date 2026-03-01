import java.util.*;

public class bai4 {

    public static void main(String[] args) {

        List<String> cases = Arrays.asList(
                "Cúm A",
                "Sốt xuất huyết",
                "Cúm A",
                "Covid-19",
                "Cúm A",
                "Sốt xuất huyết"
        );

        Map<String, Integer> diseaseCount = new TreeMap<>();

        for (String disease : cases) {
            if (diseaseCount.containsKey(disease)) {
                diseaseCount.put(disease, diseaseCount.get(disease) + 1);
            } else {
                diseaseCount.put(disease, 1);
            }
        }

        for (Map.Entry<String, Integer> entry : diseaseCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}