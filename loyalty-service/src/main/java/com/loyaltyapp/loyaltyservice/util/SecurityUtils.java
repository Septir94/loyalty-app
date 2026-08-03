package com.loyaltyapp.loyaltyservice.util;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {
    private static final MessageResolver MESSAGE_RESOLVER = new MessageResolver();

    private SecurityUtils() {
        // utility class, no instantiation
    }

    public static String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            throw new AccessDeniedException(MESSAGE_RESOLVER.get("errors.authentication.required"));
        }

        return authentication.getName();
    }
}
