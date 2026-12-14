package defpackage;

/* JADX INFO: renamed from: ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6911ph extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6911ph(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.setValue(Boolean.FALSE);
                Boolean bool = Boolean.TRUE;
                this.R.setValue(bool);
                this.S.setValue(bool);
                break;
            case 1:
                if (MD1.c(this.Q)) {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    interfaceC6123mk1.setValue(AbstractC5868ln2.B(1, (String) interfaceC6123mk1.getValue()));
                } else {
                    InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                    interfaceC6123mk2.setValue(AbstractC5868ln2.B(1, (String) interfaceC6123mk2.getValue()));
                }
                break;
            default:
                Boolean bool2 = Boolean.FALSE;
                this.Q.setValue(bool2);
                this.R.setValue(bool2);
                this.S.setValue("");
                break;
        }
        return UG2.a;
    }
}
