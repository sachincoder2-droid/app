package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PJ extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ QJ Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PJ(QJ qj, int i) {
        super(0);
        this.P = i;
        this.Q = qj;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.Q.T;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                break;
            case 1:
                QJ.b(this.Q, true);
                break;
            default:
                QJ.b(this.Q, false);
                break;
        }
        return UG2.a;
    }
}
