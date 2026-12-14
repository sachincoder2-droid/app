package defpackage;

/* JADX INFO: renamed from: Pb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1566Pb0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1566Pb0(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC2190Vb0.d((XZ0) this.Q, this.R, this.S, new C6232n90(1, "", "boss", false));
                break;
            case 1:
                AbstractC2190Vb0.d((XZ0) this.Q, this.R, this.S, new C6232n90(2, "", "", false));
                break;
            case 2:
                this.R.setValue(null);
                InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                LR2 lr2 = (LR2) interfaceC6123mk1.getValue();
                LR2 lr3 = LR2.O;
                if (lr2 == lr3) {
                    this.Q.a();
                } else {
                    interfaceC6123mk1.setValue(lr3);
                }
                break;
            default:
                if (!((Boolean) this.R.getValue()).booleanValue() && !Bf3.f(this.S)) {
                    this.Q.a();
                }
                break;
        }
        return UG2.a;
    }
}
