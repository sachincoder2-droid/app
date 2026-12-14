package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9600zj implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC9600zj(C2094Ud0 c2094Ud0) {
        this.O = 4;
        this.Q = c2094Ud0;
        this.P = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4791hm c4791hmG;
        C4791hm c4791hmG2;
        switch (this.O) {
            case 0:
                VO1 vo1 = (VO1) ((C7131qW2) this.Q).Q;
                boolean z = vo1.S;
                boolean z2 = this.P;
                if (z != z2) {
                    vo1.S = z2;
                    vo1.F();
                    return;
                }
                return;
            case 1:
                C0142Bj c0142Bj = (C0142Bj) ((C6666om0) this.Q).P;
                c0142Bj.q = this.P;
                if (c0142Bj.g == 2) {
                    c0142Bj.a();
                    return;
                }
                return;
            case 2:
                C6173mx c6173mx = (C6173mx) this.Q;
                boolean z3 = c6173mx.a;
                boolean z4 = this.P;
                if (z3 == z4) {
                    return;
                }
                c6173mx.a = z4;
                if (!z4) {
                    C3229bx c3229bx = c6173mx.g;
                    if (c3229bx != null) {
                        c3229bx.c(new C0098Ay("The camera control has became inactive."));
                        c6173mx.g = null;
                        return;
                    }
                    return;
                }
                if (c6173mx.b) {
                    C8316ux c8316ux = c6173mx.c;
                    c8316ux.getClass();
                    c8316ux.P.execute(new RunnableC6709ox(c8316ux, 1));
                    c6173mx.b = false;
                    return;
                }
                return;
            case 3:
                C0406Dx c0406Dx = (C0406Dx) this.Q;
                boolean z5 = this.P;
                c0406Dx.k0 = z5;
                if (z5 && c0406Dx.n0 == 2) {
                    c0406Dx.G(false);
                    return;
                }
                return;
            default:
                C2094Ud0 c2094Ud0 = (C2094Ud0) this.Q;
                boolean z6 = this.P;
                c2094Ud0.getClass();
                Object obj = C2094Ud0.m;
                synchronized (obj) {
                    try {
                        C1678Qd0 c1678Qd0 = c2094Ud0.a;
                        c1678Qd0.a();
                        RA0 ra0J = RA0.j(c1678Qd0.a);
                        try {
                            c4791hmG = c2094Ud0.c.G();
                            if (ra0J != null) {
                                ra0J.r();
                            }
                        } catch (Throwable th) {
                            if (ra0J != null) {
                                ra0J.r();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    int i = c4791hmG.b;
                    if (i == 5) {
                        c4791hmG2 = c2094Ud0.g(c4791hmG);
                    } else {
                        if (i == 3) {
                            c4791hmG2 = c2094Ud0.g(c4791hmG);
                        } else {
                            if (!z6 && !c2094Ud0.d.a(c4791hmG)) {
                                return;
                            }
                            c4791hmG2 = c2094Ud0.b(c4791hmG);
                        }
                    }
                    synchronized (obj) {
                        try {
                            C1678Qd0 c1678Qd1 = c2094Ud0.a;
                            c1678Qd1.a();
                            RA0 ra0J2 = RA0.j(c1678Qd1.a);
                            try {
                                c2094Ud0.c.E(c4791hmG2);
                                if (ra0J2 != null) {
                                    ra0J2.r();
                                }
                            } catch (Throwable th3) {
                                if (ra0J2 != null) {
                                    ra0J2.r();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (c2094Ud0) {
                        if (c2094Ud0.k.size() != 0 && !TextUtils.equals(c4791hmG.a, c4791hmG2.a)) {
                            Iterator it = c2094Ud0.k.iterator();
                            if (it.hasNext()) {
                                AbstractC9355yo2.m(it.next());
                                throw null;
                            }
                        }
                    }
                    if (c4791hmG2.b == 4) {
                        String str = c4791hmG2.a;
                        synchronized (c2094Ud0) {
                            c2094Ud0.j = str;
                        }
                    }
                    int i2 = c4791hmG2.b;
                    if (i2 == 5) {
                        c2094Ud0.h(new C2302Wd0());
                        return;
                    } else if (i2 == 2 || i2 == 1) {
                        c2094Ud0.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        c2094Ud0.i(c4791hmG2);
                        return;
                    }
                } catch (C2302Wd0 e) {
                    c2094Ud0.h(e);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC9600zj(Object obj, boolean z, int i) {
        this.O = i;
        this.Q = obj;
        this.P = z;
    }
}
