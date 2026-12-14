package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: pM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6821pM0 {
    public static final RA0 b = new RA0("LibraryVersion", "");
    public static final C6821pM0 c = new C6821pM0();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final String a(String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        RA0 ra0 = b;
        Je3.f(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        property = null;
        String property = null;
        InputStream inputStream2 = null;
        try {
            try {
                resourceAsStream = C6821pM0.class.getResourceAsStream("/" + str + ".properties");
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        String str3 = str + " version is " + property;
                        if (Log.isLoggable((String) ra0.P, 2)) {
                            ra0.v(str3);
                        }
                    } else {
                        String str4 = "Failed to get app version for libraryName: " + str;
                        if (Log.isLoggable((String) ra0.P, 5)) {
                            ra0.v(str4);
                        }
                    }
                } catch (IOException unused) {
                    String str5 = property;
                    inputStream = resourceAsStream;
                    str2 = str5;
                    String str6 = "Failed to get app version for libraryName: " + str;
                    if (Log.isLoggable((String) ra0.P, 6)) {
                        ra0.v(str6);
                    }
                    InputStream inputStream3 = inputStream;
                    property = str2;
                    resourceAsStream = inputStream3;
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = resourceAsStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                str2 = null;
            }
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (IOException unused4) {
                }
            }
            if (property == null) {
                if (Log.isLoggable((String) ra0.P, 3)) {
                    ra0.v(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                }
                property = "UNKNOWN";
            }
            concurrentHashMap.put(str, property);
            return property;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
