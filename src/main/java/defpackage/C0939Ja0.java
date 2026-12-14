package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: Ja0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0939Ja0 {
    public static final C0939Ja0 a = new C0939Ja0();
    public static final HashMap b = new HashMap();
    public static final C2544Yl2 c;
    public static final ZN1 d;

    static {
        C2544Yl2 c2544Yl2A = U63.a(0);
        c = c2544Yl2A;
        d = new ZN1(c2544Yl2A);
    }

    public static void e(long j, String str) {
        HashMap map = b;
        Long l = (Long) map.get(str);
        if (l == null) {
            l = 0L;
        }
        long jLongValue = l.longValue();
        if (j == 0) {
            map.remove(str);
        } else {
            map.put(str, Long.valueOf(j));
        }
        if (jLongValue != j) {
            C2544Yl2 c2544Yl2 = c;
            c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
        }
    }

    public final synchronized void a(String str) {
        Long l = (Long) b.get(str);
        if (l == null) {
            return;
        }
        long jLongValue = l.longValue();
        Set set = AbstractC0731Ha0.a;
        e((jLongValue > SystemClock.elapsedRealtime() ? 1 : (jLongValue == SystemClock.elapsedRealtime() ? 0 : -1)) > 0 ? Long.MAX_VALUE : 0L, str);
    }

    public final synchronized boolean b(String str) {
        Long l;
        try {
            Set set = AbstractC0731Ha0.a;
            l = (Long) b.get(str);
            if (l == null) {
                l = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
        return l.longValue() > SystemClock.elapsedRealtime();
    }

    public final synchronized void c(String str, EnumC0627Ga0 enumC0627Ga0) {
        Long l = (Long) b.get(str);
        if (l == null) {
            return;
        }
        long jLongValue = l.longValue();
        Set set = AbstractC0731Ha0.a;
        e(AbstractC0731Ha0.b(jLongValue, SystemClock.elapsedRealtime(), enumC0627Ga0), str);
    }

    public final synchronized void d() {
        HashMap map = b;
        if (map.isEmpty()) {
            return;
        }
        map.clear();
        C2544Yl2 c2544Yl2 = c;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
    }
}
