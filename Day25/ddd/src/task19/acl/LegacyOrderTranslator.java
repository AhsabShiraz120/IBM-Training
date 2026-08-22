package task19.acl;

import java.math.BigDecimal;
import java.time.LocalDate;
import task16.Money;

/**
 * Anti-Corruption Layer (ACL) between the legacy system and the modern
 * bounded context. It translates LegacyOrderRecord into the modern
 * domain's Order model, isolating the modern domain from legacy
 * concepts, formats, and naming so legacy quirks never "leak" inward.
 */
public class LegacyOrderTranslator {

    public Order translate(LegacyOrderRecord legacyRecord) {
        String customerId = normalizeCustomerId(legacyRecord.CUST_NO);
        LocalDate orderDate = LocalDate.parse(legacyRecord.ORD_DT, Order.LEGACY_DATE_FORMAT);
        Money total = centsToMoney(legacyRecord.AMT_CENTS, legacyRecord.CUR_CD);
        return new Order(customerId, orderDate, total);
    }

    /** Strips legacy leading zero-padding, e.g. "000123" -> "123". */
    private String normalizeCustomerId(String legacyCustNo) {
        return String.valueOf(Long.parseLong(legacyCustNo));
    }

    /** Converts legacy integer cents into a proper decimal Money value object. */
    private Money centsToMoney(long amountInCents, String currencyCode) {
        BigDecimal amount = BigDecimal.valueOf(amountInCents, 2); // scale = 2 decimal places
        return new Money(amount, currencyCode);
    }
}
