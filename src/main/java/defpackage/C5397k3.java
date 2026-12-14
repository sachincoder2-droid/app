package defpackage;

/* JADX INFO: renamed from: k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5397k3 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5397k3(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8878x22 c8878x22, String str, String str2, String str3) {
        super(0);
        this.P = str;
        this.Q = i;
        this.R = str2;
        this.S = str3;
        this.T = c8878x22;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Integer numJ = AbstractC7743sn2.j(10, (String) this.U.getValue());
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        if (numJ == null) {
            interfaceC6123mk1.setValue(this.P);
        } else {
            int iIntValue = numJ.intValue();
            int i = this.Q;
            if (iIntValue > i || numJ.intValue() < 1900) {
                interfaceC6123mk1.setValue(this.R);
            } else {
                C3809e62 c3809e62 = S72.g;
                int iIntValue2 = numJ.intValue();
                c3809e62.getClass();
                if (i - iIntValue2 < 18) {
                    interfaceC6123mk1.setValue(this.S);
                } else {
                    this.T.k(numJ);
                }
            }
        }
        return UG2.a;
    }
}
