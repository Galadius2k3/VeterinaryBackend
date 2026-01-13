package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.serviceBody;
import Team12.VeterinaryWebServices.dto.request.serviceCommentBody;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.model.service;
import Team12.VeterinaryWebServices.model.service_comments;
import Team12.VeterinaryWebServices.repository.accountRepository;
import Team12.VeterinaryWebServices.repository.serviceCommentRepository;
import Team12.VeterinaryWebServices.repository.serviceRepository;
import Team12.VeterinaryWebServices.viewmodel.serviceVM;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class serviceService {

    private final serviceRepository serviceRepository;
    private final serviceCommentRepository serviceCommentRepository;
    private final accountRepository accountRepository;

    public response create(serviceBody request){

        service s = serviceRepository.getServiceByCode(request.getServiceCode());
        if(s != null)
            return new response(custom.SERVICE_ALREADY_EXIST);

        s = new service(
                request.getServiceCode(),
                request.getServiceName(),
                request.getWorkingDate(),
                request.getServicePrice(),
                request.getDescription()
        );
        serviceRepository.save(s);
        return new response("Service created!",HttpStatus.OK);
    }

    public response update(serviceBody request){

        service s = serviceRepository.getServiceByCode(request.getServiceCode());
        if(s == null)
            return new response(custom.SERVICE_NOT_FOUND);

        s.setServiceNAME(request.getServiceName());
        s.setWorking_date(request.getWorkingDate());
        s.setServicePRICE(request.getServicePrice());
        s.setServiceDESCRIPTION(request.getDescription());
        serviceRepository.save(s);

        return new response("Service updated!",HttpStatus.OK);
    }

    public response delete(String serviceCode){

        service s = serviceRepository.getServiceByCode(serviceCode);
        if(s == null)
            return new response(custom.SERVICE_NOT_FOUND);

        serviceRepository.delete(s);
        return new response("Service deleted!",HttpStatus.OK);
    }

    public response displayServices(String search, String serviceCode){
        List<service> list = serviceRepository.getAllServiceByCondition("%"+search+"%",serviceCode);
        if (list.isEmpty())
            return new response(custom.SERVICE_NOT_FOUND);
        return new response(list.stream().map(serviceVM.serviceDisplay::from).toList(), HttpStatus.OK);
    }

    public response getServiceDetail(String serviceCode){
        service s = serviceRepository.getServiceByCode(serviceCode);
        if(s != null)
            return new response(serviceVM.serviceDetail.from(s),HttpStatus.OK);
        else
            return new response(custom.SERVICE_NOT_FOUND);
    }

    public response getOverallRating(String serviceCODE){
        service s = serviceRepository.getServiceByCode(serviceCODE);
        if(s != null){
            List<Integer> sRatings = serviceCommentRepository.getServiceRatings(serviceCODE);
            if(!sRatings.isEmpty())
            {
                Map<Integer,Integer> OverallRatings = new HashMap<>();
                for(Integer rating : sRatings)
                    OverallRatings.put(rating, OverallRatings.getOrDefault(rating,0) + 1);
                return new response(OverallRatings,HttpStatus.OK);
            }
            return new response(custom.SERVICERATINGS_NOT_FOUND);
        }
        else
            return new response(custom.SERVICE_NOT_FOUND);
    }

    public response postComment(serviceCommentBody request){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        service s = serviceRepository.getServiceByCode(request.getServiceCODE());

        if(s == null)
            return new response(custom.SERVICE_NOT_FOUND);

        service_comments sC = new service_comments(
                s,a,request.getServiceRating(),request.getContent()
        );

        serviceCommentRepository.save(sC);

        return new response("Comment posted!",HttpStatus.OK);
    }


    @Scheduled(fixedRate = 60000)
    private void calculateServiceRating() {
        List<service> all = serviceRepository.findAll();
        if(all.isEmpty())
            return;
        for (service s : all){
            if(s.getComments().isEmpty())
                continue;
            String code = s.getServiceCODE();
            s.setServiceRATING(serviceCommentRepository.averageServiceRating(code));
            serviceRepository.save(s);
        }
    }
}
