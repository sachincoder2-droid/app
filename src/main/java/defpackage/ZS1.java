package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ZS1 {
    public long a;
    public final HashMap b;

    public ZS1(int i) {
        switch (i) {
            case 1:
                this.a = 600000L;
                this.b = new HashMap();
                break;
            case 2:
                this.a = Long.MIN_VALUE;
                this.b = new HashMap();
                break;
            default:
                this.a = 20000L;
                this.b = new HashMap();
                break;
        }
    }

    public static boolean c(ZS1 zs1, String str) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zs1.b) {
            Long l = (Long) zs1.b.get(str);
            zs1.b.put(str, Long.valueOf(jCurrentTimeMillis));
            Iterator it = zs1.b.entrySet().iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                if (jCurrentTimeMillis - ((Number) ((Map.Entry) it.next()).getValue()).longValue() > zs1.a) {
                    it.remove();
                }
            }
            if (l != null && jCurrentTimeMillis - l.longValue() < zs1.a && jCurrentTimeMillis >= l.longValue()) {
                z = true;
            }
        }
        return z;
    }

    public LO2 a(long j, long j2, String str) {
        LO2 lo2;
        synchronized (this.b) {
            d(j2);
            lo2 = (LO2) this.b.get(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
            if (lo2 == null || lo2.a != j || j2 < lo2.b) {
                lo2 = null;
            }
        }
        return lo2;
    }

    public void b(String str) {
        synchronized (this.b) {
            this.b.remove(str);
        }
    }

    public void d(long j) {
        AbstractC8159uM.v(this.b.entrySet(), new C3252c20(j, this, 10), true);
    }
}
