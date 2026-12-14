package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X40 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ T40 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X40(InterfaceC6123mk1 interfaceC6123mk1, T40 t40, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = t40;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.setValue((String) obj);
                AbstractC5952m63.c(this.R, this.S, this.T, this.U, this.Q, this.V, this.W, this.X);
                break;
            default:
                this.Q.setValue((String) obj);
                AbstractC5952m63.c(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Q);
                break;
        }
        return UG2.a;
    }
}
