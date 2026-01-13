package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.apmInvoiceBody;
import Team12.VeterinaryWebServices.dto.request.bookApmBody;
import Team12.VeterinaryWebServices.enums.apmStatus;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.*;
import Team12.VeterinaryWebServices.repository.*;
import Team12.VeterinaryWebServices.viewmodel.appointmentVM;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class appointmentService {

    private final appointmentRepository appointmentRepository;
    private final appointmentDetailsRepository appointmentDetailRepository;
    private final accountRepository accountRepository;
    private final petRepository petRepository;
    private final serviceRepository serviceRepository;
    private final departmentRepository departmentRepository;
    private final appointmentInvoiceRepository appointmentInvoiceRepository;

    public response getCurrentUserAppointment(){

        SecurityContext contextHolder = SecurityContextHolder.getContext();
        List<appointment> list = appointmentRepository.getUserAppointment(Long.valueOf(contextHolder.getAuthentication().getName()));

        if(list.isEmpty())
            return new response(custom.APPOINTMENT_NOT_FOUND);

        return new response(list.stream().map(appointmentVM.appointmentDisplay::from).toList(), HttpStatus.OK);
    }

    public response bookAppointment(bookApmBody request){

        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        pet p = petRepository.getByPetID(request.getPetID());
        department d = departmentRepository.getDepartmentByID(request.getDepartmentID());

        if(p == null || p.getAccount() != a)
            return new response(custom.NOT_YOUR_PET);

        if(request.getServicesCODE().isEmpty())
            return new response("Choose at least one service!",HttpStatus.BAD_REQUEST);

        if(d == null)
           return new response(custom.DEPARTMENT_NOT_FOUND);

        appointment ap = new appointment(a,p,request.getDateTime(),d);
        appointmentRepository.save(ap);

        for(String code : request.getServicesCODE())
        {
            service s = serviceRepository.getServiceByCode(code);
            if(s == null)
            {
                appointmentRepository.delete(ap);
                return new response("Service with code " + code + " doesn't exist!",HttpStatus.BAD_REQUEST);
            }

            appointmentDetails appointmentDetails = new appointmentDetails(ap,s);
            appointmentDetailRepository.save(appointmentDetails);
        }
        
        return new response("Appointment booked!",HttpStatus.OK);
    }

    public response payAppointment(apmInvoiceBody request){

        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        appointment apm = appointmentRepository.getAppointment(request.getAppointmentID());

        if(apm == null || apm.getAccount() != a)
            return new response(custom.APPOINTMENT_NOT_FOUND);

        appointmentInvoice invoice = new appointmentInvoice(a,apm,request.getPaymentMethod(),request.getTotal());
        appointmentInvoiceRepository.save(invoice);
        apm.setAppointmentInvoice(invoice);
        apm.setAppointmentSTATUS(apmStatus.Complete);
        appointmentRepository.save(apm);

        return new response("Appointment invoice added!",HttpStatus.OK);
    }

    public response getDetails(Long appointmentID){

        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        appointment apm = appointmentRepository.getAppointment(appointmentID);

        if(apm == null || apm.getAccount() != a)
                return new response(custom.APPOINTMENT_NOT_FOUND);
        return new response(appointmentVM.appointmentDetails.from(apm),HttpStatus.OK);
    }

    public response getAllUserAppointmentInvoices(){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        List<appointmentInvoice> list = appointmentInvoiceRepository.getAllUserAppointmentInvoices(Long.valueOf(contextHolder.getAuthentication().getName()));
        return new response(list.stream().map(appointmentVM.appointmentInvoices::from).toList(),HttpStatus.OK);
    }

    //Admin only:
    public response getAllAppointmentInvoices(){
        List<appointmentInvoice> list = appointmentInvoiceRepository.getAllAppointmentInvoices();
        return new response(list.stream().map(appointmentVM.appointmentInvoices::from).toList(),HttpStatus.OK);
    }
}
