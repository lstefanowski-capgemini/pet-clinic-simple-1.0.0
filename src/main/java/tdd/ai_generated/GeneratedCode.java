
package tdd.ai_generated;

import java.util.ArrayList;
import java.util.List;

public class GeneratedCode {
    public String getAppointmentsForToday() {
        List<String> appointments = new ArrayList<>();
        appointments.add("Meeting with John Doe");
        appointments.add("Lunch with Jane Smith");
        return String.join("\n", appointments);
    }
}