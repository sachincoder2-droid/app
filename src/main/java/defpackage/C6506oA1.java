package defpackage;

/* JADX INFO: renamed from: oA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6506oA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ NR1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6506oA1(NR1 nr1, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = nr1;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.l("hangup");
                this.R.setValue(Boolean.FALSE);
                break;
            case 1:
                this.Q.l("hangup");
                this.R.setValue(Boolean.FALSE);
                break;
            case 2:
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q.Y;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                this.R.setValue(Boolean.valueOf(this.Q.X));
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    NR1 nr1 = this.Q;
                    AbstractC5030if3.f(nr1.A, null, 0, new KR1(nr1, "call", "pc", null), 3);
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                }
                break;
        }
        return UG2.a;
    }
}
