package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ta1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7949ta1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7949ta1(int i, C2862aa1 c2862aa1, int i2) {
        super(1);
        this.P = i2;
        this.Q = i;
        this.R = c2862aa1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
        int i = this.Q;
        switch (this.P) {
            case 0:
                String strL = AbstractC9316yf3.l(i, (C7095qN2) obj);
                if (strL != null) {
                    interfaceC0139Bi0.k(strL);
                }
                return ug2;
            case 1:
                String strL2 = AbstractC9316yf3.l(i, (C7095qN2) obj);
                if (strL2 != null) {
                    interfaceC0139Bi0.k(strL2);
                }
                return ug2;
            case 2:
                String strL3 = AbstractC9316yf3.l(i, (C7095qN2) obj);
                if (strL3 != null) {
                    interfaceC0139Bi0.k(strL3);
                }
                return ug2;
            case 3:
                String strL4 = AbstractC9316yf3.l(i, (C7095qN2) obj);
                if (strL4 != null) {
                    interfaceC0139Bi0.k(strL4);
                }
                return ug2;
            default:
                JX0 jx0E = ((C6869pY0) obj).c.e(i);
                if (jx0E == null || !((Boolean) interfaceC0139Bi0.k(jx0E.a)).booleanValue()) {
                    return null;
                }
                List list = C5663l22.a;
                ZB0 zb0 = jx0E.b;
                return new C4593h22(zb0.O, "••••••••", zb0.P + 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7949ta1(InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = 4;
        this.Q = 1;
        this.R = interfaceC0139Bi0;
    }
}
