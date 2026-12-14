package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: xU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8996xU0 {
    public static final C6946pp0 a;

    static {
        String property;
        int i = AbstractC8563vr2.a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            List listN = Z42.n(Z42.d(Arrays.asList(new C2865ab()).iterator()));
            Iterator it = listN.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iB = ((C2865ab) next).b();
                    do {
                        Object next2 = it.next();
                        int iB2 = ((C2865ab) next2).b();
                        if (iB < iB2) {
                            next = next2;
                            iB = iB2;
                        }
                    } while (it.hasNext());
                }
            }
            C2865ab c2865ab = (C2865ab) next;
            if (c2865ab != null) {
                try {
                    C6946pp0 c6946pp0A = c2865ab.a(listN);
                    if (c6946pp0A != null) {
                        a = c6946pp0A;
                        return;
                    }
                } catch (Throwable th) {
                    c2865ab.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
