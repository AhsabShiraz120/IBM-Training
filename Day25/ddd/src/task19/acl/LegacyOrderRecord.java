package task19.acl;

/**
 * Data as understood by the LEGACY system: flat, string-based fields,
 * inconsistent naming, dates as raw strings, amounts in cents as long.
 * This class simulates a legacy/external API model we do not control.
 */
public class LegacyOrderRecord {

    public String CUST_NO;      // legacy customer number, e.g. "000123"
    public String ORD_DT;       // legacy date format, e.g. "20240115"
    public long AMT_CENTS;      // amount in cents, e.g. 199900 = $1999.00
    public String CUR_CD;       // currency code, e.g. "USD"

    public LegacyOrderRecord(String custNo, String ordDt, long amtCents, String curCd) {
        this.CUST_NO = custNo;
        this.ORD_DT = ordDt;
        this.AMT_CENTS = amtCents;
        this.CUR_CD = curCd;
    }
}
