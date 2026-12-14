package defpackage;

/* JADX INFO: renamed from: fX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4186fX extends AbstractC2902ai1 implements InterfaceC2722a30 {
    public final C1703Qj1 b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;

    public C4186fX(C1703Qj1 c1703Qj1) {
        this.b0 = c1703Qj1;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        AbstractC5030if3.f(E0(), null, 0, new C3918eX(this, null), 3);
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        ji0.b();
        boolean z = this.c0;
        C4898iA c4898iA = ji0.O;
        if (z) {
            InterfaceC2990b30.e0(ji0, C8427vM.b(0.3f, C8427vM.b), 0L, c4898iA.d(), 0.0f, null, 122);
        } else if (this.d0 || this.e0) {
            InterfaceC2990b30.e0(ji0, C8427vM.b(0.1f, C8427vM.b), 0L, c4898iA.d(), 0.0f, null, 122);
        }
    }
}
