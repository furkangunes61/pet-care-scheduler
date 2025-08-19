import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable {
    private String appointmentType;
    private LocalDateTime appointmentDateTime;
    private String note;

    public Appointment(String appointmentType, LocalDateTime appointmentDateTime, String note) {
        this.appointmentType = appointmentType;
        this.appointmentDateTime = appointmentDateTime;
        this.note = note;
    }

    public Appointment(String appointmentType, LocalDateTime appointmentDateTime) {
        this.appointmentType = appointmentType;
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "Appointment | " + "Type: " + appointmentType + " DateTime: " + appointmentDateTime + " Note: " + note;
    }
}
