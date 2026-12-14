package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.JsonParser;
import defpackage.C8664wE0;
import defpackage.EE0;
import defpackage.FE0;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class JsonUtil {
    private JsonUtil() {
    }

    public static boolean isValidString(String str) {
        return JsonParser.isValidString(str);
    }

    public static EE0 parseJson(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).h();
        } catch (FE0 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }

    public static C8664wE0 parseJsonArray(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).g();
        } catch (FE0 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }
}
