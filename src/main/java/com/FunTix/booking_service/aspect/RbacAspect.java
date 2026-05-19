package com.FunTix.booking_service.aspect;

import com.FunTix.booking_service.entity.Role;
import com.FunTix.booking_service.utils.AllowRoles;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class RbacAspect {
    private final HttpServletRequest request;

    @Around(value = "@annotation(allowRolesAnnotationValues)")
    public Object validateRoles(ProceedingJoinPoint pjp, AllowRoles allowRolesAnnotationValues) throws Throwable {
        String rolesHeaderValue = request.getHeader("X-Roles");
        if (rolesHeaderValue == null || rolesHeaderValue.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No roles found. Access denied!");
        }
        List<Role> userRoles = Arrays.stream(rolesHeaderValue.split(",")).map(Role::valueOf).toList();
        List<Role> allowedRoles = Arrays.stream(allowRolesAnnotationValues.value()).toList();
        boolean isAllowed = userRoles.stream().anyMatch(allowedRoles::contains);
        if (!isAllowed) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No allowed roles found. Access denied!");
        }
        return pjp.proceed();
    }
}
