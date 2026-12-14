package defpackage;

/* JADX INFO: renamed from: eE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3843eE0 extends AbstractC2773aE0 {
    public final /* synthetic */ int S;
    public final I22 T;
    public final /* synthetic */ C5181jE0 U;

    public /* synthetic */ C3843eE0(C5181jE0 c5181jE0, I22 i22, int i) {
        this.S = i;
        this.U = c5181jE0;
        this.T = i22;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        switch (this.S) {
            case 0:
                C5181jE0 c5181jE0 = this.U;
                Object objZ = c5181jE0.Z();
                if (!(objZ instanceof C5752lN)) {
                    objZ = AbstractC5659l13.f(objZ);
                }
                ((H22) this.T).h(c5181jE0, objZ);
                break;
            default:
                ((H22) this.T).h(this.U, UG2.a);
                break;
        }
    }
}
