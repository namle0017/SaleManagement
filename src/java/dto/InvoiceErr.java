package dto;

/**
 *
 * @author Admin
 */
public class InvoiceErr {

    private String invIdErr;
    private String invDateErr;
    private String customerErr;
    private String userIDErr;
    private String invDeleteErr;
    private String viewDetailErr;

    public InvoiceErr() {
        this.invIdErr = "";
        this.invDateErr = "";
        this.customerErr = "";
        this.userIDErr = "";
        this.invDeleteErr = "";
        this.viewDetailErr = "";
    }

    public String getInvIdErr() {
        return invIdErr;
    }

    public void setInvIdErr(String invIdErr) {
        this.invIdErr = invIdErr;
    }

    public String getInvDateErr() {
        return invDateErr;
    }

    public void setInvDateErr(String invDateErr) {
        this.invDateErr = invDateErr;
    }

    public String getCustomerErr() {
        return customerErr;
    }

    public void setCustomerErr(String customerErr) {
        this.customerErr = customerErr;
    }

    public String getUserIDErr() {
        return userIDErr;
    }

    public void setUserIDErr(String userIDErr) {
        this.userIDErr = userIDErr;
    }

    public String getInvDeleteErr() {
        return invDeleteErr;
    }

    public void setInvDeleteErr(String invDeleteErr) {
        this.invDeleteErr = invDeleteErr;
    }

    public String getViewDetailErr() {
        return viewDetailErr;
    }

    public void setViewDetailErr(String viewDetailErr) {
        this.viewDetailErr = viewDetailErr;
    }
}
