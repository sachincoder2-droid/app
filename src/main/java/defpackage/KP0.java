package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KP0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KP0(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.R = interfaceC0035Ai0;
        this.Q = interfaceC0139Bi0;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.S.setValue(Boolean.FALSE);
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                } else {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.Q;
                    if (interfaceC0139Bi0 != null) {
                        interfaceC0139Bi0.k("play_friends");
                    }
                }
                break;
            default:
                String string = AbstractC5868ln2.s0((String) this.S.getValue()).toString();
                if (string.length() > 0) {
                    this.Q.k(string);
                } else {
                    this.R.a();
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KP0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC6123mk1;
    }
}
