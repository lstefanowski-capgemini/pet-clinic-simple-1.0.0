
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GeneratedCode {
    private final AppointmentRepository appointmentRepository;

    public GeneratedCode(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        LocalDate today = LocalDate.now();
        List<Appointment> appointmentsForToday = new ArrayList<>();
        for (Appointment appointment : appointmentRepository.findAll()) {
            if (appointment.getDate().isEqual(today)) {
                appointmentsForToday.add(appointment);
            }
        }

        StringBuilder appointmentDetails = new StringBuilder();
        for (Appointment appointment : appointmentsForToday) {
            appointmentDetails.append("Pet: ").append(appointment.getPet().getName()).append(", Vet: ")
                    .append(appointment.getVet().getName()).append(", Date: ").append(appointment.getDate())
                    .append(", Time: ").append(appointment.getTime()).append("\n");
        }

        return appointmentDetails.toString();
    }
}