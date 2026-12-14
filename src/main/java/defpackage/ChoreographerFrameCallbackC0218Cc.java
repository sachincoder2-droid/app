package defpackage;

import android.view.Choreographer;

/* JADX INFO: renamed from: Cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0218Cc implements Choreographer.FrameCallback {
    public final /* synthetic */ InterfaceC2077Tz O;
    public final /* synthetic */ InterfaceC0139Bi0 P;

    public ChoreographerFrameCallbackC0218Cc(C2181Uz c2181Uz, C0322Dc c0322Dc, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = c2181Uz;
        this.P = interfaceC0139Bi0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object nu1;
        try {
            nu1 = this.P.k(Long.valueOf(j));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        this.O.l(nu1);
    }
}
