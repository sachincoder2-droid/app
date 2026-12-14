package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: t00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7794t00 implements InterfaceC8062u00 {
    public final Future O;

    public C7794t00(ScheduledFuture scheduledFuture) {
        this.O = scheduledFuture;
    }

    @Override // defpackage.InterfaceC8062u00
    public final void a() {
        this.O.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.O + ']';
    }
}
