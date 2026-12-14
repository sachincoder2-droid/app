package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Am2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0053Am2 implements Runnable {
    public final C8693wL1 O;
    public final C1504Ol2 P;
    public final boolean Q;
    public final int R;

    public RunnableC0053Am2(C8693wL1 c8693wL1, C1504Ol2 c1504Ol2, boolean z, int i) {
        this.O = c8693wL1;
        this.P = c1504Ol2;
        this.Q = z;
        this.R = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FW2 fw2B;
        if (this.Q) {
            C8693wL1 c8693wL1 = this.O;
            C1504Ol2 c1504Ol2 = this.P;
            int i = this.R;
            c8693wL1.getClass();
            String str = c1504Ol2.a.a;
            synchronized (c8693wL1.k) {
                fw2B = c8693wL1.b(str);
            }
            C8693wL1.d(fw2B, i);
        } else {
            C8693wL1 c8693wL2 = this.O;
            C1504Ol2 c1504Ol3 = this.P;
            int i2 = this.R;
            c8693wL2.getClass();
            String str2 = c1504Ol3.a.a;
            synchronized (c8693wL2.k) {
                try {
                    if (c8693wL2.f.get(str2) != null) {
                        Ki3.w().getClass();
                    } else {
                        Set set = (Set) c8693wL2.h.get(str2);
                        if (set != null && set.contains(c1504Ol3)) {
                            C8693wL1.d(c8693wL2.b(str2), i2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Ki3 ki3W = Ki3.w();
        Ki3.U("StopWorkRunnable");
        String str3 = this.P.a.a;
        ki3W.getClass();
    }
}
