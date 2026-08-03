package com.loyaltyapp.loyaltyservice.util;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
public class MessageResolver {
    private final MessageSource messageSource;

    public MessageResolver() {
        this.messageSource = new org.springframework.context.support.ResourceBundleMessageSource();
        ((org.springframework.context.support.ResourceBundleMessageSource) this.messageSource).setBasenames("messages");
        ((org.springframework.context.support.ResourceBundleMessageSource) this.messageSource).setDefaultEncoding("UTF-8");
    }

    public MessageResolver(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String get(String code, Object... args) {
        Locale locale = resolveLocale(LocaleContextHolder.getLocale());
        return messageSource.getMessage(code, args, locale);
    }

    private Locale resolveLocale(Locale locale) {
        if (locale == null) {
            return Locale.ENGLISH;
        }
        if ("id".equalsIgnoreCase(locale.getLanguage()) || "in".equalsIgnoreCase(locale.getLanguage())
                || "IN".equalsIgnoreCase(locale.getCountry())) {
            return Locale.forLanguageTag("id");
        }
        return locale;
    }
}
