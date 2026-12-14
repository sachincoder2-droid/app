package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: dt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3748dt0 extends C2321Wi {
    public final /* synthetic */ C4016et0 m;

    public C3748dt0(C4016et0 c4016et0) {
        this.m = c4016et0;
    }

    @Override // defpackage.C2321Wi
    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // defpackage.C2321Wi
    public final void l() {
        this.m.e(9);
        C2466Xs0 c2466Xs0 = this.m.b;
        synchronized (c2466Xs0) {
            long j = c2466Xs0.d0;
            long j2 = c2466Xs0.c0;
            if (j < j2) {
                return;
            }
            c2466Xs0.c0 = j2 + 1;
            c2466Xs0.e0 = System.nanoTime() + ((long) 1000000000);
            c2466Xs0.W.c(new C2154Us0(NK.h(new StringBuilder(), c2466Xs0.R, " ping"), 0, c2466Xs0), 0L);
        }
    }

    public final void m() {
        if (j()) {
            throw k(null);
        }
    }
}
