package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JV {
    public static final YJ1 i;
    public GV e;
    public long f;
    public long g;
    public final int a = 48;
    public final long b = 20000;
    public final long c = 1500;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    static {
        Q50 q50 = Q50.O;
        i = new YJ1(6, q50, q50);
    }

    public final void a(GV gv) {
        int i2;
        if (gv.e) {
            return;
        }
        gv.e = true;
        long j = gv.d;
        if (j <= 0 || (i2 = gv.a) <= 0) {
            return;
        }
        this.f += j;
        this.g += (long) i2;
    }

    public final synchronized boolean b() {
        return this.d.isEmpty() && this.h.isEmpty();
    }

    public final synchronized void c(int i2, List list, long j, long j2, boolean z, C2862aa1 c2862aa1) {
        try {
            GV gv = this.e;
            if (gv != null) {
                a(gv);
            }
            int i3 = 0;
            GV gv2 = new GV(i2 < 0 ? 0 : i2, j);
            this.e = gv2;
            int i4 = 2;
            if (z) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    FV fv = (FV) it.next();
                    int i5 = fv.b;
                    if (i5 == 2) {
                        this.h.add(new EV(fv.a, i5, "tagged"));
                        it.remove();
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                HV hv = (HV) it2.next();
                if (!z || hv.b != i4) {
                    ArrayList arrayList = this.d;
                    C5329jn c5329jn = hv.a;
                    arrayList.add(new FV(c5329jn, hv.b, ((Number) c2862aa1.k(c5329jn.a)).longValue(), j2, 0L, gv2, AbstractC9316yf3.i(hv.c, i3, gv2.a)));
                    i3 = 0;
                    i4 = 2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized YJ1 d(long j, long j2) {
        YJ1 yj1;
        long j3;
        try {
            if (this.d.isEmpty() && this.h.isEmpty()) {
                return i;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(this.h);
            this.h.clear();
            synchronized (this) {
                long j4 = this.g;
                long j5 = 0;
                long jC = j4 > 0 ? AbstractC9316yf3.c(this.f / j4, 1L) : 3428L;
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    FV fv = (FV) it.next();
                    GV gv = fv.f;
                    if (gv == null || !gv.e || gv.d > j5) {
                        if (gv == null) {
                            j3 = fv.e;
                        } else if (gv.e) {
                            long j6 = gv.b;
                            int i2 = gv.a;
                            j3 = j6 + (i2 > 0 ? (gv.d * ((long) fv.g)) / ((long) i2) : 0L);
                        } else {
                            j3 = (((long) fv.g) * jC) + gv.b;
                        }
                        long j7 = fv.c;
                        long j8 = this.a;
                        long j9 = j7 * j8;
                        long j10 = jC;
                        if (j > (this.c * j8) + j3) {
                            arrayList2.add(new EV(fv.a, fv.b, "late"));
                            it.remove();
                        } else {
                            long j11 = j3 - j9;
                            if (j >= j11) {
                                arrayList.add(new IV(fv.a, fv.b, j7, (j - j11) / j8));
                                it.remove();
                            } else if (j2 - fv.d > this.b) {
                                arrayList2.add(new EV(fv.a, fv.b, "stale"));
                                it.remove();
                            }
                        }
                        jC = j10;
                        j5 = 0;
                    } else {
                        arrayList2.add(new EV(fv.a, fv.b, "silent"));
                        it.remove();
                    }
                }
                yj1 = new YJ1(6, arrayList, arrayList2);
            }
            return yj1;
        } catch (Throwable th) {
            throw th;
        }
    }
}
