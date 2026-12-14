package defpackage;

/* JADX INFO: renamed from: Er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0486Er extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486Er(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.R = interfaceC0139Bi0;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        switch (this.P) {
            case 0:
                C9476zG0 c9476zG0 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue((String) interfaceC6123mk2.getValue());
                interfaceC0139Bi0.k((String) interfaceC6123mk2.getValue());
                break;
            default:
                Double dI = AbstractC7475rn2.i((String) interfaceC6123mk2.getValue());
                if (dI != null) {
                    interfaceC0139Bi0.k(Double.valueOf(dI.doubleValue()));
                }
                interfaceC6123mk2.setValue("");
                interfaceC6123mk1.setValue("");
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486Er(InterfaceC6123mk1 interfaceC6123mk1, C7081qK0 c7081qK0, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = interfaceC6123mk1;
        this.R = c7081qK0;
        this.S = interfaceC6123mk2;
    }
}
