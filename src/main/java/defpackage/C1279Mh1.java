package defpackage;

/* JADX INFO: renamed from: Mh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1279Mh1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1279Mh1(int i, InterfaceC0035Ai0 interfaceC0035Ai0, String str) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
        String str = this.Q;
        switch (this.P) {
            case 0:
                C5137j42 c5137j42 = (C5137j42) obj;
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.n;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[9];
                c8352v42.a(c5137j42, Float.valueOf(1.0f));
                AbstractC8084u42.e(c5137j42, str);
                c5137j42.f(AbstractC4871i42.b, new I0(null, new K4(10, interfaceC0035Ai0)));
                break;
            default:
                C5137j42 c5137j43 = (C5137j42) obj;
                AbstractC8084u42.e(c5137j43, str);
                c5137j43.f(AbstractC4871i42.b, new I0(null, new K4(11, interfaceC0035Ai0)));
                break;
        }
        return ug2;
    }
}
