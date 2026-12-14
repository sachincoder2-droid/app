package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: eN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3879eN0 implements InterfaceC6021mN0, InterfaceC4303fy {
    public final InterfaceC6289nN0 P;
    public final C0622Fz Q;
    public final Object O = new Object();
    public boolean R = false;

    public C3879eN0(InterfaceC6289nN0 interfaceC6289nN0, C0622Fz c0622Fz) {
        this.P = interfaceC6289nN0;
        this.Q = c0622Fz;
        if (interfaceC6289nN0.f().d.a(EnumC3344cN0.R)) {
            c0622Fz.o();
        } else {
            c0622Fz.t();
        }
        interfaceC6289nN0.f().a(this);
    }

    @Override // defpackage.InterfaceC4303fy
    public final InterfaceC1449Ny a() {
        return this.Q.e0;
    }

    public final void c(InterfaceC9392yy interfaceC9392yy) {
        C0622Fz c0622Fz = this.Q;
        synchronized (c0622Fz.Y) {
            try {
                C6666om0 c6666om0 = AbstractC9660zy.a;
                if (!c0622Fz.S.isEmpty() && !((C1501Ol) ((C6666om0) c0622Fz.X).P).equals((C1501Ol) c6666om0.P)) {
                    throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
                }
                c0622Fz.X = c6666om0;
                AbstractC9355yo2.m(c6666om0.d(InterfaceC9392yy.c, null));
                c0622Fz.d0.getClass();
                c0622Fz.O.c(c0622Fz.X);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(List list) {
        synchronized (this.O) {
            C0622Fz c0622Fz = this.Q;
            synchronized (c0622Fz.Y) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(c0622Fz.S);
                linkedHashSet.addAll(list);
                try {
                    c0622Fz.A(linkedHashSet, false);
                } catch (IllegalArgumentException e) {
                    throw new C0310Cz(e.getMessage());
                }
            }
        }
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_DESTROY)
    public void onDestroy(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.O) {
            C0622Fz c0622Fz = this.Q;
            c0622Fz.y((ArrayList) c0622Fz.w());
        }
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_PAUSE)
    public void onPause(InterfaceC6289nN0 interfaceC6289nN0) {
        this.Q.O.b(false);
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_RESUME)
    public void onResume(InterfaceC6289nN0 interfaceC6289nN0) {
        this.Q.O.b(true);
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_START)
    public void onStart(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.O) {
            try {
                if (!this.R) {
                    this.Q.o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_STOP)
    public void onStop(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.O) {
            try {
                if (!this.R) {
                    this.Q.t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC6289nN0 p() {
        InterfaceC6289nN0 interfaceC6289nN0;
        synchronized (this.O) {
            interfaceC6289nN0 = this.P;
        }
        return interfaceC6289nN0;
    }

    public final List q() {
        List listUnmodifiableList;
        synchronized (this.O) {
            listUnmodifiableList = Collections.unmodifiableList(this.Q.w());
        }
        return listUnmodifiableList;
    }

    public final void r() {
        synchronized (this.O) {
            try {
                if (this.R) {
                    return;
                }
                onStop(this.P);
                this.R = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.O) {
            try {
                if (this.R) {
                    this.R = false;
                    if (this.P.f().d.a(EnumC3344cN0.R)) {
                        onStart(this.P);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
