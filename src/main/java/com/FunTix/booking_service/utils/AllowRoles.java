package com.FunTix.booking_service.utils;

import com.FunTix.booking_service.entity.Role;
import org.hibernate.tool.schema.TargetType;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AllowRoles {
    Role[] value();
}
