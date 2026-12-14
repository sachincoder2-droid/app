package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M80 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ String P = "PrimaryNotEditable";
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0141Bi2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M80(boolean z, String str, String str2, String str3, EU eu, InterfaceC0141Bi2 interfaceC0141Bi2) {
        super(1);
        this.Q = z;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.U = eu;
        this.V = interfaceC0141Bi2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5137j42 c5137j42 = (C5137j42) obj;
        if (AbstractC2894ag3.b(this.P, "SecondaryEditable")) {
            AbstractC8084u42.g(c5137j42, 0);
            String str = this.Q ? this.R : this.S;
            C8352v42 c8352v42 = C7548s42.b;
            InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[0];
            c8352v42.a(c5137j42, str);
            AbstractC8084u42.e(c5137j42, this.T);
        } else {
            AbstractC8084u42.g(c5137j42, 6);
        }
        c5137j42.f(AbstractC4871i42.b, new I0(null, new C4595h3((EU) this.U, this.V)));
        return UG2.a;
    }
}
