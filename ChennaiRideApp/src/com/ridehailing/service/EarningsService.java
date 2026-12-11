
package com.ridehailing.service;

import com.ridehailing.model.common.Money;

public class EarningsService {

    private static final int COMMISSION_PERCENTAGE = 20;
    private static final int GST_PERCENTAGE = 5;

    public Money calculateCommission(Money rideFare) {

        validateAmount(rideFare);

        return rideFare.percent(COMMISSION_PERCENTAGE);
    }

    public Money calculateCaptainEarning(Money rideFare) {

        validateAmount(rideFare);

        Money commission = calculateCommission(rideFare);

        return rideFare.minus(commission);
    }

    public Money calculateGst(Money taxableAmount) {

        validateAmount(taxableAmount);

        return taxableAmount.percent(GST_PERCENTAGE);
    }

    public Money calculateTotalWithGst(Money amount) {

        validateAmount(amount);

        return amount.plus(calculateGst(amount));
    }

    private void validateAmount(Money amount) {

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Amount cannot be null");
        }
    }
}
