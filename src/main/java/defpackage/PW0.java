package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PW0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5625ku Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PW0(C5625ku c5625ku, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c5625ku;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        C5625ku c5625ku = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                Map map = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(c5625ku);
                break;
            case 1:
                Map map2 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(c5625ku);
                break;
            default:
                interfaceC6123mk1.setValue(c5625ku);
                break;
        }
        return ug2;
    }
}
