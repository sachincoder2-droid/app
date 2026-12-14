package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Ux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2173Ux implements InterfaceC1861Rx {
    public static final long e = TimeUnit.SECONDS.toNanos(2);
    public static final /* synthetic */ int f = 0;
    public final C8316ux a;
    public final int b;
    public boolean c = false;
    public final Executor d;

    public C2173Ux(C8316ux c8316ux, int i, Executor executor) {
        this.a = c8316ux;
        this.b = i;
        this.d = executor;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final boolean a() {
        return this.b == 0;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final InterfaceFutureC7364rO0 b(TotalCaptureResult totalCaptureResult) {
        if (!C2277Vx.b(this.b, totalCaptureResult) || this.a.c0) {
            return Z03.f(Boolean.FALSE);
        }
        this.c = true;
        C2010Ti0 c2010Ti0B = C2010Ti0.b(Kf3.i(new C2069Tx(this)));
        C2069Tx c2069Tx = new C2069Tx(this);
        Executor executor = this.d;
        c2010Ti0B.getClass();
        RunnableC6784pD runnableC6784pDN = Z03.n(c2010Ti0B, c2069Tx, executor);
        C8548vo c8548vo = new C8548vo(3);
        return Z03.n(runnableC6784pDN, new C6666om0(c8548vo, 21), AbstractC3162bg3.b());
    }

    @Override // defpackage.InterfaceC1861Rx
    public final void c() {
        if (this.c) {
            this.a.W.b(null, false);
        }
    }
}
