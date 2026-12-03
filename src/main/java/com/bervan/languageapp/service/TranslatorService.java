package com.bervan.languageapp.service;

import com.google.cloud.translate.Translate;
import com.google.cloud.translate.TranslateOptions;
import com.google.cloud.translate.Translation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TranslatorService {
    private final Translate translate;

    public TranslatorService(@Value("${translation.api.key:}") String apiKey) {
        TranslateOptions.Builder options = TranslateOptions.newBuilder();
        if (apiKey != null && !apiKey.isBlank()) {
            options.setApiKey(apiKey);
        }
        this.translate = options.build().getService();
    }

    public String translate(String value, String language) {
        if (value.length() > 500) {
            throw new RuntimeException("Too long value to be translated!");
        }
        String sourceLanguage = null;
        if (language.equals("EN")) {
            sourceLanguage = "en-US";
        } else if (language.equals("ES")) {
            sourceLanguage = "es-ES";
        } else {
            throw new IllegalArgumentException("Language symbol is not supported!");
        }

        String targetLanguage = "pl";
        Translation translation = translate.translate(value,
                Translate.TranslateOption.sourceLanguage(sourceLanguage),
                Translate.TranslateOption.targetLanguage(targetLanguage));

        return translation.getTranslatedText();
    }
}
