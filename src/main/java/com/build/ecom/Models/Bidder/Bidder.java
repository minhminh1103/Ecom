package com.build.ecom.Models.Bidder;

import com.build.ecom.Models.Role;
import com.build.ecom.Models.Status;
import com.build.ecom.Models.User;

/** Người đặt giá trong phiên đấu giá. */
public class Bidder extends User {

    public Bidder() {
        super();
        setRole(Role.BIDDER);
        setStatus(Status.ACTIVE);
    }

    public Bidder(int id, String name, String email, Status status) {
        super(id, name, email, Role.BIDDER, status);
    }
}
