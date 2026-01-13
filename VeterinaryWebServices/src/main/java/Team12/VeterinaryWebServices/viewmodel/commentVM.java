package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.item_comments;
import Team12.VeterinaryWebServices.model.service_comments;

import java.time.LocalDateTime;

public record commentVM() {

    public record itemComments(Long itemCommentID, String profileName, int commentRating, String content){
        public static itemComments from (item_comments iC){
            return new itemComments(
                    iC.getItemCommentID(),
                    iC.getAccount().getProfile().getProfileNAME(),
                    iC.getItemRATING(),
                    iC.getCommentCONTENT()
            );
        }
    }

    public record serviceComments(Long serviceCommentID, String profileIMG, LocalDateTime commentTime, String profileName, int serviceRating, String content){
        public static serviceComments from (service_comments sC){
            return new serviceComments(
                    sC.getServiceCommentID(),
                    sC.getAccount().getProfile().getProfileIMAGE(),
                    sC.getCommentDATE(),
                    sC.getAccount().getProfile().getProfileNAME(),
                    sC.getServiceRATING(),
                    sC.getCommentCONTENT()
            );
        }
    }
}
