package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: renamed from: Um0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2130Um0 implements BZ1, InterfaceC1212Lq1, InterfaceC4085f80 {
    public final Context O;
    public final C4190fY Q;
    public boolean R;
    public final C8693wL1 U;
    public final YJ1 V;
    public final QQ W;
    public Boolean Y;
    public final C1563Pa1 Z;
    public final C6595oW2 a0;
    public final C5166jA1 b0;
    public final HashMap P = new HashMap();
    public final Object S = new Object();
    public final NY T = new NY(17);
    public final HashMap X = new HashMap();

    static {
        Ki3.U("GreedyScheduler");
    }

    public C2130Um0(Context context, QQ qq, TD2 td2, C8693wL1 c8693wL1, YJ1 yj1, C6595oW2 c6595oW2) {
        this.O = context;
        C7781sx0 c7781sx0 = qq.c;
        LS1 ls1 = qq.f;
        this.Q = new C4190fY(this, ls1, c7781sx0);
        this.b0 = new C5166jA1(ls1, yj1);
        this.a0 = c6595oW2;
        this.Z = new C1563Pa1(td2);
        this.W = qq;
        this.U = c8693wL1;
        this.V = yj1;
    }

    @Override // defpackage.BZ1
    public final void a(String str) {
        Runnable runnable;
        if (this.Y == null) {
            this.Y = Boolean.valueOf(AbstractC7621sL1.a(this.O));
        }
        if (!this.Y.booleanValue()) {
            Ki3.w().getClass();
            return;
        }
        if (!this.R) {
            this.U.a(this);
            this.R = true;
        }
        Ki3.w().getClass();
        C4190fY c4190fY = this.Q;
        if (c4190fY != null && (runnable = (Runnable) c4190fY.d.remove(str)) != null) {
            ((Handler) c4190fY.b.O).removeCallbacks(runnable);
        }
        for (C1504Ol2 c1504Ol2 : this.T.I(str)) {
            this.b0.a(c1504Ol2);
            this.V.w(c1504Ol2, -512);
        }
    }

    @Override // defpackage.InterfaceC1212Lq1
    public final void b(C9006xW2 c9006xW2, AbstractC6844pS abstractC6844pS) {
        boolean zContainsKey;
        C3382cW2 c3382cW2D = Mg3.d(c9006xW2);
        boolean z = abstractC6844pS instanceof C6308nS;
        YJ1 yj1 = this.V;
        C5166jA1 c5166jA1 = this.b0;
        NY ny = this.T;
        if (!z) {
            Ki3 ki3W = Ki3.w();
            c3382cW2D.toString();
            ki3W.getClass();
            C1504Ol2 c1504Ol2H = ny.H(c3382cW2D);
            if (c1504Ol2H != null) {
                c5166jA1.a(c1504Ol2H);
                yj1.w(c1504Ol2H, ((C6576oS) abstractC6844pS).a);
                return;
            }
            return;
        }
        synchronized (ny.P) {
            zContainsKey = ((LinkedHashMap) ny.Q).containsKey(c3382cW2D);
        }
        if (zContainsKey) {
            return;
        }
        Ki3 ki3W2 = Ki3.w();
        c3382cW2D.toString();
        ki3W2.getClass();
        C1504Ol2 c1504Ol2L = ny.L(c3382cW2D);
        c5166jA1.b(c1504Ol2L);
        yj1.v(c1504Ol2L, null);
    }

    @Override // defpackage.BZ1
    public final void c(C9006xW2... c9006xW2Arr) {
        boolean zContainsKey;
        long jMax;
        boolean zContainsKey2;
        if (this.Y == null) {
            this.Y = Boolean.valueOf(AbstractC7621sL1.a(this.O));
        }
        if (!this.Y.booleanValue()) {
            Ki3.w().getClass();
            return;
        }
        if (!this.R) {
            this.U.a(this);
            this.R = true;
        }
        HashSet<C9006xW2> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int length = c9006xW2Arr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            C9006xW2 c9006xW2 = c9006xW2Arr[i2];
            C3382cW2 c3382cW2D = Mg3.d(c9006xW2);
            NY ny = this.T;
            synchronized (ny.P) {
                zContainsKey = ((LinkedHashMap) ny.Q).containsKey(c3382cW2D);
            }
            if (!zContainsKey) {
                synchronized (this.S) {
                    try {
                        C3382cW2 c3382cW2D2 = Mg3.d(c9006xW2);
                        C2026Tm0 c2026Tm0 = (C2026Tm0) this.X.get(c3382cW2D2);
                        if (c2026Tm0 == null) {
                            int i3 = c9006xW2.k;
                            this.W.c.getClass();
                            c2026Tm0 = new C2026Tm0(i3, System.currentTimeMillis());
                            this.X.put(c3382cW2D2, c2026Tm0);
                        }
                        jMax = (((long) Math.max((c9006xW2.k - c2026Tm0.a) - 5, i)) * 30000) + c2026Tm0.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(c9006xW2.a(), jMax);
                this.W.c.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c9006xW2.b != 1) {
                    continue;
                } else if (jCurrentTimeMillis < jMax2) {
                    C4190fY c4190fY = this.Q;
                    if (c4190fY != null) {
                        HashMap map = c4190fY.d;
                        Runnable runnable = (Runnable) map.remove(c9006xW2.a);
                        LS1 ls1 = c4190fY.b;
                        if (runnable != null) {
                            ((Handler) ls1.O).removeCallbacks(runnable);
                        }
                        RunnableC2218Vi0 runnableC2218Vi0 = new RunnableC2218Vi0((Object) c4190fY, (Object) c9006xW2, false, 4);
                        map.put(c9006xW2.a, runnableC2218Vi0);
                        c4190fY.c.getClass();
                        ((Handler) ls1.O).postDelayed(runnableC2218Vi0, jMax2 - System.currentTimeMillis());
                    }
                } else if (c9006xW2.b()) {
                    C5504kS c5504kS = c9006xW2.j;
                    if (c5504kS.c) {
                        Ki3 ki3W = Ki3.w();
                        c9006xW2.toString();
                        ki3W.getClass();
                    } else if (!c5504kS.h.isEmpty()) {
                        Ki3 ki3W2 = Ki3.w();
                        c9006xW2.toString();
                        ki3W2.getClass();
                    } else {
                        hashSet.add(c9006xW2);
                        hashSet2.add(c9006xW2.a);
                    }
                } else {
                    NY ny2 = this.T;
                    C3382cW2 c3382cW2D3 = Mg3.d(c9006xW2);
                    synchronized (ny2.P) {
                        zContainsKey2 = ((LinkedHashMap) ny2.Q).containsKey(c3382cW2D3);
                    }
                    if (!zContainsKey2) {
                        Ki3.w().getClass();
                        C1504Ol2 c1504Ol2L = this.T.L(Mg3.d(c9006xW2));
                        this.b0.b(c1504Ol2L);
                        this.V.v(c1504Ol2L, null);
                    }
                }
            }
            i2++;
            i = 0;
        }
        synchronized (this.S) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    Ki3.w().getClass();
                    for (C9006xW2 c9006xW3 : hashSet) {
                        C3382cW2 c3382cW2D4 = Mg3.d(c9006xW3);
                        if (!this.P.containsKey(c3382cW2D4)) {
                            this.P.put(c3382cW2D4, UV2.a(this.Z, c9006xW3, this.a0.b, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.InterfaceC4085f80
    public final void d(C3382cW2 c3382cW2, boolean z) {
        SD0 sd0;
        C1504Ol2 c1504Ol2H = this.T.H(c3382cW2);
        if (c1504Ol2H != null) {
            this.b0.a(c1504Ol2H);
        }
        synchronized (this.S) {
            sd0 = (SD0) this.P.remove(c3382cW2);
        }
        if (sd0 != null) {
            Ki3 ki3W = Ki3.w();
            Objects.toString(c3382cW2);
            ki3W.getClass();
            sd0.g(null);
        }
        if (z) {
            return;
        }
        synchronized (this.S) {
            this.X.remove(c3382cW2);
        }
    }

    @Override // defpackage.BZ1
    public final boolean e() {
        return false;
    }
}
