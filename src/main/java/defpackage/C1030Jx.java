package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: renamed from: Jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1030Jx implements InterfaceC1861Rx {
    public final C8316ux a;
    public final C1909Sj b;
    public final int c;
    public boolean d = false;

    public C1030Jx(C8316ux c8316ux, int i, C1909Sj c1909Sj) {
        this.a = c8316ux;
        this.c = i;
        this.b = c1909Sj;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final boolean a() {
        return this.c == 0;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final InterfaceFutureC7364rO0 b(TotalCaptureResult totalCaptureResult) {
        if (!C2277Vx.b(this.c, totalCaptureResult)) {
            return Z03.f(Boolean.FALSE);
        }
        this.d = true;
        C2010Ti0 c2010Ti0B = C2010Ti0.b(Kf3.i(new O2(this, 6)));
        C8548vo c8548vo = new C8548vo(1);
        ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
        c2010Ti0B.getClass();
        return Z03.n(c2010Ti0B, new C6666om0(c8548vo, 21), executorC3510d00B);
    }

    @Override // defpackage.InterfaceC1861Rx
    public final void c() {
        if (this.d) {
            this.a.U.a(false, true);
            this.b.b = false;
        }
    }
}
