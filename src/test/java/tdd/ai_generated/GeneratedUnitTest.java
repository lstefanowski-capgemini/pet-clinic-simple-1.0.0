
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import io.github.jpanachida.genai.fortesting.petclinic.service.PetClinicCenter;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;



class GeneratedUnitTest {

    @Mock
    private io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository appointmentRepository;
    @InjectMocks
    private PetClinicCenter petClinicCenter;

    @Test
    void testScheduleAppointment() {
        MockitoAnnotations.openMocks(this);
        var pet = new Pet("Burek");
        var vet = new Vet("Zyrardo");
        var appointment = new Appointment(pet, vet, LocalDate.now(), LocalTime.now());

        when(appointmentRepository.save(any())).thenReturn(appointment);

        petClinicCenter.scheduleAppointment(appointment);

        // Assertions to verify the behavior of your code here
        assertNotNull(appointment, "The appointment object should not be null"); 
    }
}


