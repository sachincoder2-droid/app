package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: pp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6946pp0 extends QU implements InterfaceC2852aY {
    public final Handler P;
    public final String Q;
    public final boolean R;
    public final C6946pp0 S;

    public C6946pp0(Handler handler, String str, boolean z) {
        this.P = handler;
        this.Q = str;
        this.R = z;
        this.S = z ? this : new C6946pp0(handler, str, true);
    }

    @Override // defpackage.InterfaceC2852aY
    public final InterfaceC8062u00 c0(long j, final Runnable runnable, PU pu) {
        if (this.P.postDelayed(runnable, AbstractC9316yf3.f(j, 4611686018427387903L))) {
            return new InterfaceC8062u00() { // from class: op0
                @Override // defpackage.InterfaceC8062u00
                public final void a() {
                    this.O.P.removeCallbacks(runnable);
                }
            };
        }
        v0(pu, runnable);
        return C1407Nn1.O;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6946pp0) {
            C6946pp0 c6946pp0 = (C6946pp0) obj;
            if (c6946pp0.P == this.P && c6946pp0.R == this.R) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.P) ^ (this.R ? 1231 : 1237);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        if (this.P.post(runnable)) {
            return;
        }
        v0(pu, runnable);
    }

    @Override // defpackage.QU
    public final String toString() {
        C6946pp0 c6946pp0;
        String str;
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp1 = AbstractC8996xU0.a;
        if (this == c6946pp1) {
            str = "Dispatchers.Main";
        } else {
            try {
                c6946pp0 = c6946pp1.S;
            } catch (UnsupportedOperationException unused) {
                c6946pp0 = null;
            }
            str = this == c6946pp0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.Q;
        if (string == null) {
            string = this.P.toString();
        }
        return this.R ? AbstractC3708dj.j(string, ".immediate") : string;
    }

    @Override // defpackage.QU
    public final boolean u0() {
        return (this.R && AbstractC2894ag3.b(Looper.myLooper(), this.P.getLooper())) ? false : true;
    }

    public final void v0(PU pu, Runnable runnable) {
        AbstractC7981tg3.e(pu, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        AbstractC5651l00.b.s0(pu, runnable);
    }

    @Override // defpackage.InterfaceC2852aY
    public final void w(long j, C2181Uz c2181Uz) {
        RunnableC2218Vi0 runnableC2218Vi0 = new RunnableC2218Vi0(5, c2181Uz, this);
        if (this.P.postDelayed(runnableC2218Vi0, AbstractC9316yf3.f(j, 4611686018427387903L))) {
            c2181Uz.y(new C1562Pa0(6, this, runnableC2218Vi0));
        } else {
            v0(c2181Uz.S, runnableC2218Vi0);
        }
    }

    public C6946pp0(Handler handler) {
        this(handler, null, false);
    }
}
