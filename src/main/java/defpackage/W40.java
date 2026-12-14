package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W40 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ T40 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W40(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, T40 t40, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = t40;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
        this.Y = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.setValue(AbstractC5868ln2.s0((String) obj).toString());
                this.R.setValue(null);
                AbstractC5952m63.c(this.S, this.T, this.Q, this.U, this.V, this.W, this.X, this.Y);
                break;
            case 1:
                this.Q.setValue((String) obj);
                this.R.setValue(null);
                AbstractC5952m63.c(this.S, this.T, this.U, this.Q, this.V, this.W, this.X, this.Y);
                break;
            case 2:
                this.Q.setValue(AbstractC5868ln2.s0((String) obj).toString());
                this.R.setValue(null);
                AbstractC5952m63.c(this.S, this.T, this.U, this.V, this.W, this.Q, this.X, this.Y);
                break;
            default:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                this.Q.setValue(AbstractC5868ln2.p0(5, sb.toString()));
                this.R.setValue(null);
                AbstractC5952m63.c(this.S, this.T, this.U, this.V, this.W, this.X, this.Q, this.Y);
                break;
        }
        return UG2.a;
    }
}
