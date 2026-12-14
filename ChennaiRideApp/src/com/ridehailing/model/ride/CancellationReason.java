
package com.ridehailing.model.ride;

public enum CancellationReason {

    CUSTOMER_CANCELLED(Party.CUSTOMER),
    CAPTAIN_CANCELLED(Party.CAPTAIN),
    CUSTOMER_NO_SHOW(Party.CUSTOMER),
    OTP_FAILED(Party.SYSTEM);

    public enum Party {
        CUSTOMER,
        CAPTAIN,
        SYSTEM
    }

    private final Party party;

    CancellationReason(Party party) {
        this.party = party;
    }

    public Party getParty() {
        return party;
    }

    public boolean isCustomerCancellation() {
        return party == Party.CUSTOMER;
    }

    public boolean isCaptainCancellation() {
        return party == Party.CAPTAIN;
    }

    public boolean isSystemCancellation() {
        return party == Party.SYSTEM;
    }
}
