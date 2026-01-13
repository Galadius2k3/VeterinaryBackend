package Team12.VeterinaryWebServices.viewmodel;

import java.time.LocalDateTime;

import Team12.VeterinaryWebServices.model.purchaseDetails;
import Team12.VeterinaryWebServices.model.purchaseInvoice;

public record purchaseVM() {
    public record purchaseInvoices(Long purchaseInvoiceID, String userName, LocalDateTime createdDate,
            LocalDateTime paidDate, String paymentMethod, long total) {
        public static purchaseInvoices from(purchaseInvoice pI) {
            return new purchaseInvoices(
                    pI.getPurchaseInvoiceID(),
                    pI.getAccount().getUsername(),
                    pI.getCreated_date(),
                    pI.getPaid_date(),
                    pI.getPaymentMethod().toString(),
                    pI.getTotal());
        }
    }

    public record purchaseDETAILS(String itemNAME, long price   , int itemQUANTITY) {
        public static purchaseDETAILS from(purchaseDetails pD) {
            return new purchaseDETAILS(
                    pD.getItem().getItemNAME(),
                    pD.getItem().getItemPRICE() * pD.getItemQUANTITY(),
                    pD.getItemQUANTITY());
        }
    }
}
