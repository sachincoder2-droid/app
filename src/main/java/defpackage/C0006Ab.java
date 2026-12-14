package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: Ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006Ab implements InterfaceC8133uF1 {
    public ZL0 a;
    public C2020Tk2 b;
    public C4143fM0 c;
    public C3398ca2 d;

    @Override // defpackage.InterfaceC8133uF1
    public final void a(C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1, GA2 ga2, C2316Wg2 c2316Wg2, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        C4143fM0 c4143fM0 = this.c;
        if (c4143fM0 != null) {
            C2805aM0 c2805aM0 = c4143fM0.a0;
            synchronized (c2805aM0.c) {
                try {
                    c2805aM0.j = c6775pA2;
                    c2805aM0.l = interfaceC2247Vp1;
                    c2805aM0.k = ga2;
                    c2805aM0.m = c6298nP1;
                    c2805aM0.n = c6298nP2;
                    if (c2805aM0.e || c2805aM0.d) {
                        c2805aM0.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void b(C6775pA2 c6775pA2, C8593vz0 c8593vz0, C0317Da2 c0317Da2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        j(new Q2(c6775pA2, this, c8593vz0, c0317Da2, interfaceC0139Bi0, 2));
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void c() {
        j(null);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void d(C6775pA2 c6775pA2, C6775pA2 c6775pA3) {
        C4143fM0 c4143fM0 = this.c;
        if (c4143fM0 != null) {
            boolean z = (SA2.a(c4143fM0.V.b, c6775pA3.b) && AbstractC2894ag3.b(c4143fM0.V.c, c6775pA3.c)) ? false : true;
            c4143fM0.V = c6775pA3;
            int size = c4143fM0.X.size();
            for (int i = 0; i < size; i++) {
                InputConnectionC2818aP1 inputConnectionC2818aP1 = (InputConnectionC2818aP1) ((WeakReference) c4143fM0.X.get(i)).get();
                if (inputConnectionC2818aP1 != null) {
                    inputConnectionC2818aP1.g = c6775pA3;
                }
            }
            C2805aM0 c2805aM0 = c4143fM0.a0;
            synchronized (c2805aM0.c) {
                c2805aM0.j = null;
                c2805aM0.l = null;
                c2805aM0.k = null;
                c2805aM0.m = null;
                c2805aM0.n = null;
            }
            if (AbstractC2894ag3.b(c6775pA2, c6775pA3)) {
                if (z) {
                    RA0 ra0 = c4143fM0.P;
                    int iE = SA2.e(c6775pA3.b);
                    int iD = SA2.d(c6775pA3.b);
                    SA2 sa2 = c4143fM0.V.c;
                    int iE2 = sa2 != null ? SA2.e(sa2.a) : -1;
                    SA2 sa3 = c4143fM0.V.c;
                    ra0.n().updateSelection((View) ra0.P, iE, iD, iE2, sa3 != null ? SA2.d(sa3.a) : -1);
                    return;
                }
                return;
            }
            if (c6775pA2 != null && (!AbstractC2894ag3.b(c6775pA2.a.O, c6775pA3.a.O) || (SA2.a(c6775pA2.b, c6775pA3.b) && !AbstractC2894ag3.b(c6775pA2.c, c6775pA3.c)))) {
                RA0 ra1 = c4143fM0.P;
                ra1.n().restartInput((View) ra1.P);
                return;
            }
            int size2 = c4143fM0.X.size();
            for (int i2 = 0; i2 < size2; i2++) {
                InputConnectionC2818aP1 inputConnectionC2818aP2 = (InputConnectionC2818aP1) ((WeakReference) c4143fM0.X.get(i2)).get();
                if (inputConnectionC2818aP2 != null) {
                    C6775pA2 c6775pA4 = c4143fM0.V;
                    RA0 ra2 = c4143fM0.P;
                    if (inputConnectionC2818aP2.k) {
                        inputConnectionC2818aP2.g = c6775pA4;
                        if (inputConnectionC2818aP2.i) {
                            ra2.n().updateExtractedText((View) ra2.P, inputConnectionC2818aP2.h, If3.m(c6775pA4));
                        }
                        SA2 sa4 = c6775pA4.c;
                        int iE3 = sa4 != null ? SA2.e(sa4.a) : -1;
                        SA2 sa5 = c6775pA4.c;
                        int iD2 = sa5 != null ? SA2.d(sa5.a) : -1;
                        long j = c6775pA4.b;
                        ra2.n().updateSelection((View) ra2.P, SA2.e(j), SA2.d(j), iE3, iD2);
                    }
                }
            }
        }
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void e() {
        InterfaceC0141Bi2 interfaceC0141Bi2;
        ZL0 zl0 = this.a;
        if (zl0 == null || (interfaceC0141Bi2 = (InterfaceC0141Bi2) AbstractC3974ei3.a(zl0, CQ.n)) == null) {
            return;
        }
        ((C7671sY) interfaceC0141Bi2).b();
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void f() {
        InterfaceC0141Bi2 interfaceC0141Bi2;
        ZL0 zl0 = this.a;
        if (zl0 == null || (interfaceC0141Bi2 = (InterfaceC0141Bi2) AbstractC3974ei3.a(zl0, CQ.n)) == null) {
            return;
        }
        ((C7671sY) interfaceC0141Bi2).a();
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void g() {
        C2020Tk2 c2020Tk2 = this.b;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.b = null;
        InterfaceC5587kk1 interfaceC5587kk1I = i();
        if (interfaceC5587kk1I != null) {
            ((C3398ca2) interfaceC5587kk1I).m();
        }
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void h(C6298nP1 c6298nP1) {
        Rect rect;
        C4143fM0 c4143fM0 = this.c;
        if (c4143fM0 != null) {
            c4143fM0.Z = new Rect(AbstractC7404rY0.l(c6298nP1.a), AbstractC7404rY0.l(c6298nP1.b), AbstractC7404rY0.l(c6298nP1.c), AbstractC7404rY0.l(c6298nP1.d));
            if (!c4143fM0.X.isEmpty() || (rect = c4143fM0.Z) == null) {
                return;
            }
            c4143fM0.O.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final InterfaceC5587kk1 i() {
        C3398ca2 c3398ca2 = this.d;
        if (c3398ca2 != null) {
            return c3398ca2;
        }
        if (!AbstractC0161Bn2.a) {
            return null;
        }
        C3398ca2 c3398ca2B = A63.b(1, 0, 3, 2);
        this.d = c3398ca2B;
        return c3398ca2B;
    }

    public final void j(Q2 q2) {
        ZL0 zl0 = this.a;
        if (zl0 == null) {
            return;
        }
        this.b = zl0.a0 ? AbstractC5030if3.f(zl0.E0(), null, 4, new YL0(zl0, new C9560zb(q2, this, zl0, null), null), 1) : null;
    }

    public final void k(ZL0 zl0) {
        if (this.a == zl0) {
            this.a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + zl0 + " but was " + this.a).toString());
    }
}
