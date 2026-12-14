package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y22 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Z22 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y22(Z22 z22, int i) {
        super(0);
        this.P = i;
        this.Q = z22;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return (InterfaceC7876tI0) this.Q.R.P;
            case 1:
                return (InterfaceC7876tI0) this.Q.R.P;
            default:
                return (GA2) this.Q.R.Q;
        }
    }
}
