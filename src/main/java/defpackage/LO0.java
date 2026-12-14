package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class LO0 implements InterfaceC0272Cp1 {
    public final AtomicBoolean O = new AtomicBoolean(true);
    public final InterfaceC0064Ap1 P;
    public final Executor Q;

    public LO0(Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        this.Q = executor;
        this.P = interfaceC0064Ap1;
    }

    @Override // defpackage.InterfaceC0272Cp1
    public final void A(Object obj) {
        this.Q.execute(new RunnableC6485o60(18, this, (MO0) obj));
    }
}
