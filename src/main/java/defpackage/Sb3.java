package defpackage;

import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class Sb3 {
    public static long a;
    public static Method b;

    public static Qb3 a(long j, long j2, long j3, String str, int i, Long l) {
        int iHashCode;
        if (l != null && l.longValue() < 21600000) {
            return new C5581kj("this_process");
        }
        if (j2 > j) {
            return new C5313jj("clock_back");
        }
        if (j2 > 0 && ((iHashCode = str.hashCode()) == -632906837 ? !str.equals("keygen_failed") : iHashCode == 3548 ? !str.equals("ok") : !(iHashCode == 175803040 ? str.equals("no_keystore") : iHashCode == 978662083 && str.equals("no_chain")))) {
            return j - j2 < 21600000 ? new C5581kj("backoff") : new C5313jj("retry");
        }
        if (j3 <= 0) {
            return new C5313jj("never");
        }
        if (262 != i) {
            return new C5313jj("version");
        }
        long j4 = j - j3;
        if (j4 < 0) {
            return new C5313jj("clock_back");
        }
        return j4 < 86400000 ? new C5581kj("fresh") : new C5313jj("due");
    }

    public static boolean b() {
        try {
            if (b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (b == null) {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) b.invoke(null, Long.valueOf(a))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
