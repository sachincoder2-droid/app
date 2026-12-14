package defpackage;

/* JADX INFO: renamed from: Rb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1774Rb0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1404Nm2 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1774Rb0(C1404Nm2 c1404Nm2, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c1404Nm2;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(this.Q);
                break;
            default:
                this.R.setValue(this.Q);
                break;
        }
        return UG2.a;
    }
}
