package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NV0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NV0(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        super(1);
        this.P = 0;
        this.R = interfaceC0139Bi0;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strL;
        Object obj2 = this.R;
        UG2 ug2 = UG2.a;
        boolean z = this.Q;
        switch (this.P) {
            case 0:
                String string = (String) obj;
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    int length = string.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = string.charAt(i);
                        if (Character.isDigit(cCharAt) || cCharAt == '.') {
                            sb.append(cCharAt);
                        }
                    }
                    string = sb.toString();
                }
                ((InterfaceC0139Bi0) obj2).k(string);
                break;
            case 1:
                C7095qN2 c7095qN2 = (C7095qN2) obj;
                if (z && (strL = AbstractC9316yf3.l(4, c7095qN2)) != null) {
                    ((InterfaceC0139Bi0) obj2).k(strL);
                }
                break;
            default:
                C5137j42 c5137j42 = (C5137j42) obj;
                if (!z) {
                    InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                    c5137j42.f(C7548s42.i, ug2);
                }
                C0949Jc2 c0949Jc2 = new C0949Jc2((C1572Pc2) obj2, 1);
                InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
                c5137j42.f(AbstractC4871i42.g, new I0(null, c0949Jc2));
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NV0(boolean z, Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = z;
        this.R = obj;
    }
}
