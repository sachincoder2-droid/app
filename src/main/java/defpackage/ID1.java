package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ID1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ID1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                CD1 cd1 = (CD1) interfaceC6123mk1.getValue();
                CD1 cd2 = CD1.DIGITS;
                if (cd1 == cd2) {
                    cd2 = CD1.TEXT;
                }
                interfaceC6123mk1.setValue(cd2);
                this.R.setValue("");
                this.S.setValue("");
                this.T.setValue(Boolean.FALSE);
                this.U.setValue(null);
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                interfaceC6123mk2.setValue((CD1) interfaceC6123mk2.getValue());
                this.R.setValue("");
                this.S.setValue("");
                this.T.setValue(Boolean.FALSE);
                this.U.setValue(null);
                break;
        }
        return UG2.a;
    }
}
