package com.loyaltyapp.loyaltyservice.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Locale;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

class MessageResolverTest {

    @Test
    void shouldResolveEnglishMessagesByDefaultLocale() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("messages");
        messageSource.setDefaultEncoding("UTF-8");

        MessageResolver resolver = new MessageResolver(messageSource);
        LocaleContextHolder.setLocale(Locale.ENGLISH);

        assertEquals("Store not found for this account", resolver.get("errors.store.not.found"));
    }

    @Test
    void shouldResolveIndonesianMessagesForInLocale() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("messages");
        messageSource.setDefaultEncoding("UTF-8");

        MessageResolver resolver = new MessageResolver(messageSource);
        LocaleContextHolder.setLocale(Locale.forLanguageTag("in"));

        assertEquals("Toko tidak ditemukan untuk akun ini", resolver.get("errors.store.not.found"));
    }
}
