package defpackage;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: renamed from: Ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0010Ac implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ C0114Bc O;

    public ChoreographerFrameCallbackC0010Ac(C0114Bc c0114Bc) {
        this.O = c0114Bc;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.O.Q.removeCallbacks(this);
        C0114Bc.v0(this.O);
        C0114Bc c0114Bc = this.O;
        synchronized (c0114Bc.R) {
            if (c0114Bc.W) {
                c0114Bc.W = false;
                List list = c0114Bc.T;
                c0114Bc.T = c0114Bc.U;
                c0114Bc.U = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) list.get(i)).doFrame(j);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0114Bc.v0(this.O);
        C0114Bc c0114Bc = this.O;
        synchronized (c0114Bc.R) {
            if (c0114Bc.T.isEmpty()) {
                c0114Bc.P.removeFrameCallback(this);
                c0114Bc.W = false;
            }
        }
    }
}
