package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Ps0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1634Ps0 extends AbstractC2064Tv2 {
    public final /* synthetic */ C1738Qs0 e;
    public final /* synthetic */ boolean f = false;
    public final /* synthetic */ E52 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1634Ps0(String str, C1738Qs0 c1738Qs0, E52 e52) {
        super(str, true);
        this.e = c1738Qs0;
        this.g = e52;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        int i;
        long jA;
        C4016et0[] c4016et0Arr;
        C1738Qs0 c1738Qs0 = this.e;
        boolean z = this.f;
        E52 e52 = this.g;
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        C2466Xs0 c2466Xs0 = c1738Qs0.P;
        synchronized (c2466Xs0.m0) {
            try {
                synchronized (c2466Xs0) {
                    try {
                        E52 e53 = c2466Xs0.g0;
                        if (!z) {
                            E52 e54 = new E52();
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & e53.a) != 0) {
                                    e54.b(i2, e53.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & e52.a) != 0) {
                                    e54.b(i3, e52.b[i3]);
                                }
                            }
                            e52 = e54;
                        }
                        c5766lQ1.O = e52;
                        jA = ((long) e52.a()) - ((long) e53.a());
                        c4016et0Arr = (jA == 0 || c2466Xs0.Q.isEmpty()) ? null : (C4016et0[]) c2466Xs0.Q.values().toArray(new C4016et0[0]);
                        c2466Xs0.g0 = (E52) c5766lQ1.O;
                        c2466Xs0.Y.c(new C1426Ns0(c2466Xs0.R + " onSettings", c2466Xs0, c5766lQ1, 0), 0L);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    c2466Xs0.m0.c((E52) c5766lQ1.O);
                } catch (IOException e) {
                    c2466Xs0.c(2, 2, e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c4016et0Arr == null) {
            return -1L;
        }
        for (C4016et0 c4016et0 : c4016et0Arr) {
            synchronized (c4016et0) {
                c4016et0.f += jA;
                if (jA > 0) {
                    c4016et0.notifyAll();
                }
            }
        }
        return -1L;
    }
}
