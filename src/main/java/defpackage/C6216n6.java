package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6216n6 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6216n6(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                K7.d.a();
                interfaceC0035Ai0.a();
                break;
            case 1:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                interfaceC0035Ai0.a();
                break;
            case 2:
                if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    interfaceC0035Ai0.a();
                }
                break;
            case 3:
                interfaceC6123mk1.setValue(null);
                interfaceC0035Ai0.a();
                break;
            case 4:
                interfaceC6123mk1.setValue(null);
                interfaceC0035Ai0.a();
                break;
            case 5:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                interfaceC0035Ai0.a();
                break;
            case 6:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                interfaceC0035Ai0.a();
                break;
            case 7:
                Map map = FL0.a;
                if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                } else {
                    interfaceC0035Ai0.a();
                }
                break;
            default:
                if (!AbstractC5257jX0.b(interfaceC6123mk1)) {
                    interfaceC0035Ai0.a();
                }
                break;
        }
        return ug2;
    }
}
