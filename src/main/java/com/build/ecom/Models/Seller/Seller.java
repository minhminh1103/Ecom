package com.build.ecom.Models.Seller;

import com.build.ecom.Models.Role;
import com.build.ecom.Models.Status;
import com.build.ecom.Models.User;

/** Người bán / đăng sản phẩm lên đấu giá. */
public class Seller extends User {

    public Seller() {
        super();
        setRole(Role.SELLER);
        setStatus(Status.ACTIVE);
    }

    public Seller(int id, String name, String email, Status status) {
        super(id, name, email, Role.SELLER, status);
    }
}
