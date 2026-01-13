package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.service;

import java.util.List;

public record serviceVM() {

    public record serviceDisplay(String serviceCode, String serviceName, float serviceRating, long servicePrice, String workingDate, String description){
        public static serviceDisplay from (service s){
            return new serviceDisplay(
                    s.getServiceCODE(),
                    s.getServiceNAME(),
                    s.getServiceRATING(),
                    s.getServicePRICE(),
                    s.getWorking_date(),
                    s.getServiceDESCRIPTION()
            );
        }
    }

    public record serviceDetail(String serviceCode, String serviceName, float serviceRating, long servicePrice, String workingDate, String description, List<commentVM.serviceComments> serviceComments){
        public static serviceDetail from (service s){
            return new serviceDetail(
                    s.getServiceCODE(),
                    s.getServiceNAME(),
                    s.getServiceRATING(),
                    s.getServicePRICE(),
                    s.getWorking_date(),
                    s.getServiceDESCRIPTION(),
                    s.getComments().stream().map(commentVM.serviceComments::from).toList()
            );
        }
    }
}
