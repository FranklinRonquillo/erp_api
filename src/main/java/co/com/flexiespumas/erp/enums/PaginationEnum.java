package co.com.flexiespumas.erp.enums;

public enum PaginationEnum {
    PRODDTATUSID, USERSTATUSID, FORMULASTATUSID, PRODUCTNAME, USERNAME, FORMULANAME, SKU, PROVIDERORCLIENTNAME, CATEGORYID,
    TAGID, BRANDID, BATCHECODE, ROLEID, TRANSACTIONTYPEID, PAGESIZE, PAGEFROM, SORT, INITDATE, ENDDATE;

    public String getParam() {
        switch (this) {
            case PRODDTATUSID:
                return "pst";
            case USERSTATUSID:
                return "ust";
            case FORMULASTATUSID:
                return "fst";
            case PRODUCTNAME:
                return "prn";
            case USERNAME:
                return "usn";
            case FORMULANAME:
                return "frn";
            case SKU:
                return "sk";
            case PROVIDERORCLIENTNAME:
                return "prvct";
            case CATEGORYID:
                return "ctg";
            case TAGID:
                return "tg";
            case BRANDID:
                return "brd";
            case BATCHECODE:
                return "bth";
            case ROLEID:
                return "rid";
            case TRANSACTIONTYPEID:
                return "tty";
            case PAGESIZE:
                return "sz";
            case PAGEFROM:
                return "pg";
            case SORT:
                return "sort";
            case INITDATE:
                return "inidt";
            case ENDDATE:
                return "enddt";
            default:
                return null;
        }
    }
}
