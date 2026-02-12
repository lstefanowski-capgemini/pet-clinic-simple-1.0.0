
import io.github.jpanachida.genai.fortesting.petclinic.application.PetClinicSimpleDemo; // Import your demo class
import io.github.jpanachida.genai.fortesting.petclinic.model.*; 
import io.github.jpanachida.genai.fortesting.petclinic.service.PetClinicCenter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalTime;

@SpringBootTest // Ensure you have Spring Boot setup for testing
public class GeneratedUnitTest { 

    @Autowired
    private PetClinicSimpleDemo petClinicDemo;

    @Autowired
    private PetClinicCenter petClinicCenter;

    @Test
    void testScheduleAppointment() {
        Pet pet = new Pet("Fido");
        Vet vet = new Vet("Dr. Smith");
        LocalDate date = LocalDate.now(); 
        LocalTime time = LocalTime.of(10, 30); // Example time

        Appointment appointment = new Appointment(pet, vet, date, time);

        petClinicCenter.scheduleAppointment(appointment); // Use the correct method

        // Add assertions to verify the appointment was scheduled successfully
    }
}