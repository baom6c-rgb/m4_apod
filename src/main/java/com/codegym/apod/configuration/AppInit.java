package com.codegym.apod.configuration;

import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() { return new Class[]{}; }

    @Override
    protected Class<?>[] getServletConfigClasses() { return new Class[]{AppConfiguration.class}; }

    @Override
    protected String[] getServletMappings() { return new String[]{"/"}; }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // No multipart here (we don't upload files in this app),
        // But if you want to set multipart limits for future, do it here.
    }
}
