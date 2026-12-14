package defpackage;

import java.io.Closeable;

/* JADX INFO: renamed from: jO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5222jO1 implements Closeable {
    public final InterfaceC2469Xt O;
    public final InterfaceC2365Wt P;
    public final /* synthetic */ Z70 Q;

    public C5222jO1(C3349cO1 c3349cO1, C3082bO1 c3082bO1, Z70 z70) {
        this.Q = z70;
        this.O = c3349cO1;
        this.P = c3082bO1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Q.a(true, true, null);
    }
}
