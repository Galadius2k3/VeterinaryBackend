package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.appointment;
import Team12.VeterinaryWebServices.model.appointmentInvoice;

import java.time.LocalDateTime;
import java.util.List;

public record appointmentVM() {

    public record appointmentDisplay(Long appointmentID, String petNAME, String petIMG, LocalDateTime appointmentDateTime, String appointmentStatus){
        public static appointmentDisplay from (appointment a){
            return new appointmentDisplay(
                    a.getAppointmentID(),
                    a.getPet().getPetNAME(),
                    a.getPet().getPetIMAGE(),
                    a.getAppointmentDATE(),
                    a.getAppointmentSTATUS().name()
            );
        }
    }

    public record appointmentDetails(Long appointmentID, String petNAME, String departmentAddress, LocalDateTime appointmentDateTime, String appointmentStatus, List<services> services){
        public static appointmentDetails from (appointment a){

            List<services> list = a.getAppointmentDetails().stream().map(apmD ->
                    new services(
                            apmD.getService().getServiceNAME(),
                            apmD.getService().getServicePRICE()
                    )).toList();

            return new appointmentDetails(
                    a.getAppointmentID(),
                    a.getPet().getPetNAME(),
                    a.getDepartment().getAddress(),
                    a.getAppointmentDATE(),
                    a.getAppointmentSTATUS().name(),
                    list
            );
        }
    }

    public record appointmentInvoices(Long appointmentID, String userName, LocalDateTime createdDate, LocalDateTime paidDate, String paymentMethod, long total){
        public static appointmentInvoices from (appointmentInvoice aI){
            return new appointmentInvoices(
                aI.getAppointmentInvoiceID(),
                aI.getAccount().getUsername(),
                aI.getCreated_date(),
                aI.getPaid_date(),
                aI.getPaymentMethod().toString(),
                aI.getTotal()
                );
        }
    }

    private record services(String serviceName, long servicePRICE){}
}
