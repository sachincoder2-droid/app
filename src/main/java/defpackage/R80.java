package defpackage;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class R80 {
    public static volatile R80 a;
    public static final R80 b;

    static {
        R80 r80 = new R80();
        Collections.emptyMap();
        b = r80;
    }

    public static R80 a() {
        R80 r80 = a;
        if (r80 == null) {
            synchronized (R80.class) {
                try {
                    r80 = a;
                    if (r80 == null) {
                        Class cls = Q80.a;
                        R80 r81 = null;
                        if (cls != null) {
                            try {
                                r81 = (R80) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (r81 == null) {
                            r81 = b;
                        }
                        a = r81;
                        r80 = r81;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r80;
    }
}
