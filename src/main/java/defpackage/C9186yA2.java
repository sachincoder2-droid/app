package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: yA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9186yA2 implements InterfaceC8133uF1 {
    public final View a;
    public final C7398rW2 b;
    public final Executor c;
    public boolean d;
    public InterfaceC0139Bi0 e;
    public InterfaceC0139Bi0 f;
    public C6775pA2 g;
    public C8593vz0 h;
    public final ArrayList i;
    public final InterfaceC2793aJ0 j;
    public Rect k;
    public final RV l;
    public final C8266uk1 m;
    public RunnableC1963Sw1 n;

    public C9186yA2(View view, PJ1 pj1) {
        C7398rW2 c7398rW2 = new C7398rW2(view);
        final Choreographer choreographer = Choreographer.getInstance();
        Executor executor = new Executor() { // from class: zA2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new ML1(runnable, 1));
            }
        };
        this.a = view;
        this.b = c7398rW2;
        this.c = executor;
        this.e = C2288Vz2.U;
        this.f = C2288Vz2.V;
        this.g = new C6775pA2(SA2.b, 4, "");
        this.h = C8593vz0.g;
        this.i = new ArrayList();
        this.j = AbstractC3969eh3.a(new C8918xA2(this, 0));
        this.l = new RV(pj1, c7398rW2);
        this.m = new C8266uk1(new EnumC8650wA2[16]);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void a(C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1, GA2 ga2, C2316Wg2 c2316Wg2, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        RV rv = this.l;
        synchronized (rv.c) {
            try {
                rv.j = c6775pA2;
                rv.l = interfaceC2247Vp1;
                rv.k = ga2;
                rv.m = c2316Wg2;
                rv.n = c6298nP1;
                rv.o = c6298nP2;
                if (rv.e || rv.d) {
                    rv.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void b(C6775pA2 c6775pA2, C8593vz0 c8593vz0, C0317Da2 c0317Da2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.d = true;
        this.g = c6775pA2;
        this.h = c8593vz0;
        this.e = c0317Da2;
        this.f = interfaceC0139Bi0;
        i(EnumC8650wA2.O);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void c() {
        i(EnumC8650wA2.O);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void d(C6775pA2 c6775pA2, C6775pA2 c6775pA3) {
        boolean z = (SA2.a(this.g.b, c6775pA3.b) && AbstractC2894ag3.b(this.g.c, c6775pA3.c)) ? false : true;
        this.g = c6775pA3;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            ZO1 zo1 = (ZO1) ((WeakReference) this.i.get(i)).get();
            if (zo1 != null) {
                zo1.d = c6775pA3;
            }
        }
        RV rv = this.l;
        synchronized (rv.c) {
            rv.j = null;
            rv.l = null;
            rv.k = null;
            rv.m = WR.c0;
            rv.n = null;
            rv.o = null;
        }
        if (AbstractC2894ag3.b(c6775pA2, c6775pA3)) {
            if (z) {
                C7398rW2 c7398rW2 = this.b;
                int iE = SA2.e(c6775pA3.b);
                int iD = SA2.d(c6775pA3.b);
                SA2 sa2 = this.g.c;
                int iE2 = sa2 != null ? SA2.e(sa2.a) : -1;
                SA2 sa3 = this.g.c;
                ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW2.Q).getValue()).updateSelection((View) c7398rW2.P, iE, iD, iE2, sa3 != null ? SA2.d(sa3.a) : -1);
                return;
            }
            return;
        }
        if (c6775pA2 != null && (!AbstractC2894ag3.b(c6775pA2.a.O, c6775pA3.a.O) || (SA2.a(c6775pA2.b, c6775pA3.b) && !AbstractC2894ag3.b(c6775pA2.c, c6775pA3.c)))) {
            C7398rW2 c7398rW3 = this.b;
            ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW3.Q).getValue()).restartInput((View) c7398rW3.P);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ZO1 zo2 = (ZO1) ((WeakReference) this.i.get(i2)).get();
            if (zo2 != null) {
                C6775pA2 c6775pA4 = this.g;
                C7398rW2 c7398rW4 = this.b;
                if (zo2.h) {
                    zo2.d = c6775pA4;
                    if (zo2.f) {
                        ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW4.Q).getValue()).updateExtractedText((View) c7398rW4.P, zo2.e, Ff3.h(c6775pA4));
                    }
                    SA2 sa4 = c6775pA4.c;
                    int iE3 = sa4 != null ? SA2.e(sa4.a) : -1;
                    SA2 sa5 = c6775pA4.c;
                    int iD2 = sa5 != null ? SA2.d(sa5.a) : -1;
                    long j = c6775pA4.b;
                    ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW4.Q).getValue()).updateSelection((View) c7398rW4.P, SA2.e(j), SA2.d(j), iE3, iD2);
                }
            }
        }
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void e() {
        i(EnumC8650wA2.Q);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void f() {
        i(EnumC8650wA2.R);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void g() {
        this.d = false;
        this.e = C2288Vz2.W;
        this.f = C2288Vz2.X;
        this.k = null;
        i(EnumC8650wA2.P);
    }

    @Override // defpackage.InterfaceC8133uF1
    public final void h(C6298nP1 c6298nP1) {
        Rect rect;
        this.k = new Rect(AbstractC7404rY0.l(c6298nP1.a), AbstractC7404rY0.l(c6298nP1.b), AbstractC7404rY0.l(c6298nP1.c), AbstractC7404rY0.l(c6298nP1.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(EnumC8650wA2 enumC8650wA2) {
        this.m.c(enumC8650wA2);
        if (this.n == null) {
            RunnableC1963Sw1 runnableC1963Sw1 = new RunnableC1963Sw1(this, 16);
            this.c.execute(runnableC1963Sw1);
            this.n = runnableC1963Sw1;
        }
    }
}
