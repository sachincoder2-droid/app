package defpackage;

/* JADX INFO: renamed from: Ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0902Ir extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0902Ir(C7599sG c7599sG, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.R = c7599sG;
        this.Q = z;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        switch (this.P) {
            case 0:
                C9476zG0 c9476zG0 = AbstractC1629Pr.a;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                String str = (String) interfaceC6123mk1.getValue();
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.T;
                ((InterfaceC6123mk1) this.U).setValue(new C5911ly1(str, (String) interfaceC6123mk2.getValue()));
                ((InterfaceC0555Fi0) this.R).j(this.Q ? "admin" : (String) interfaceC6123mk1.getValue(), (String) interfaceC6123mk2.getValue());
                break;
            default:
                if (this.Q) {
                    AbstractC5030if3.f((WU) this.R, null, 0, new C9552zZ0((C5398k30) this.U, null), 3);
                } else if (AbstractC2894ag3.b((String) this.S, "whiteboard")) {
                    U7.c((WU) this.R, (C5398k30) this.U, (C3454cm1) this.T, (String) this.S);
                } else if (!AbstractC2894ag3.b((String) this.S, "chess") || (interfaceC0035Ai0 = AbstractC3167bh3.a) == null || !((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                    ((C3454cm1) this.T).k();
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0902Ir(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str, boolean z) {
        super(0);
        this.Q = z;
        this.R = wu;
        this.S = str;
        this.T = c3454cm1;
        this.U = c5398k30;
    }
}
