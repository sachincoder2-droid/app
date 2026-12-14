package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114Bc extends QU {
    public static final C3208br2 Z = new C3208br2(C7792t.l0);
    public static final C9565zc a0 = new C9565zc(0);
    public final Choreographer P;
    public final Handler Q;
    public boolean V;
    public boolean W;
    public final C0322Dc Y;
    public final Object R = new Object();
    public final C8791wi S = new C8791wi();
    public List T = new ArrayList();
    public List U = new ArrayList();
    public final ChoreographerFrameCallbackC0010Ac X = new ChoreographerFrameCallbackC0010Ac(this);

    public C0114Bc(Choreographer choreographer, Handler handler) {
        this.P = choreographer;
        this.Q = handler;
        this.Y = new C0322Dc(choreographer, this);
    }

    public static final void v0(C0114Bc c0114Bc) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (c0114Bc.R) {
                C8791wi c8791wi = c0114Bc.S;
                runnable = (Runnable) (c8791wi.isEmpty() ? null : c8791wi.o());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c0114Bc.R) {
                    C8791wi c8791wi2 = c0114Bc.S;
                    runnable = (Runnable) (c8791wi2.isEmpty() ? null : c8791wi2.o());
                }
            }
            synchronized (c0114Bc.R) {
                if (c0114Bc.S.isEmpty()) {
                    z = false;
                    c0114Bc.V = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        synchronized (this.R) {
            this.S.h(runnable);
            if (!this.V) {
                this.V = true;
                this.Q.post(this.X);
                if (!this.W) {
                    this.W = true;
                    this.P.postFrameCallback(this.X);
                }
            }
        }
    }
}
