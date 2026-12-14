package defpackage;

/* JADX INFO: renamed from: dI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3594dI2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8682wI2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3594dI2(C8682wI2 c8682wI2, int i) {
        super(0);
        this.P = i;
        this.Q = c8682wI2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.i();
                break;
            default:
                C8682wI2 c8682wI2 = this.Q;
                C2020Tk2 c2020Tk2 = c8682wI2.i;
                if (c2020Tk2 != null) {
                    AbstractC5030if3.f(c8682wI2.h, null, 0, new C5467kI2(c2020Tk2, null), 3);
                }
                break;
        }
        return UG2.a;
    }
}
