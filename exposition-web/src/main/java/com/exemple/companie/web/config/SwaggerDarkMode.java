package com.exemple.companie.web.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springdoc.core.properties.SwaggerUiConfigParameters;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiOAuthProperties;
import org.springdoc.core.providers.ObjectMapperProvider;
import org.springdoc.webmvc.ui.SwaggerIndexPageTransformer;
import org.springdoc.webmvc.ui.SwaggerWelcomeCommon;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.resource.ResourceTransformerChain;
import org.springframework.web.servlet.resource.TransformedResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

// Swagger UI nu are dark mode în versiunea noastră, așa că adăugăm un CSS în pagina lui.
@Component
public class SwaggerDarkMode extends SwaggerIndexPageTransformer {

    // Inversează culorile paginii; blocurile de cod sunt deja închise, deci le inversăm înapoi.
    private static final String DARK_CSS = """
            <style>
              html { background: #fff; filter: invert(0.9) hue-rotate(180deg); }
              .swagger-ui .microlight { filter: invert(1) hue-rotate(180deg); }
            </style>
            </head>""";

    public SwaggerDarkMode(SwaggerUiConfigProperties config,
                           SwaggerUiOAuthProperties oauth,
                           SwaggerUiConfigParameters parameters,
                           SwaggerWelcomeCommon welcome,
                           ObjectMapperProvider mapper) {
        super(config, oauth, parameters, welcome, mapper);
    }

    @Override
    public Resource transform(HttpServletRequest request, Resource resource,
                              ResourceTransformerChain chain) throws IOException {
        Resource result = super.transform(request, resource, chain);
        if (!"index.html".equals(resource.getFilename())) {
            return result;
        }
        String html = new String(result.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        return new TransformedResource(resource,
                html.replace("</head>", DARK_CSS).getBytes(StandardCharsets.UTF_8));
    }
}
