package defpackage;

/* JADX INFO: renamed from: Ia1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0836Ia1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ QH0 Q;
    public final /* synthetic */ XO0 R;
    public final /* synthetic */ EnumC4104fC1 S;
    public final /* synthetic */ C4205fb1 T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ InterfaceC0035Ai0 d0;
    public final /* synthetic */ InterfaceC0035Ai0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0836Ia1(String str, QH0 qh0, XO0 xo0, EnumC4104fC1 enumC4104fC1, C4205fb1 c4205fb1, C3937eb1 c3937eb1, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, InterfaceC0035Ai0 interfaceC0035Ai0, EU eu) {
        super(0);
        this.P = str;
        this.Q = qh0;
        this.R = xo0;
        this.S = enumC4104fC1;
        this.T = c4205fb1;
        this.U = c3937eb1;
        this.V = str2;
        this.W = str3;
        this.X = str4;
        this.Y = str5;
        this.Z = str6;
        this.a0 = str7;
        this.b0 = str8;
        this.c0 = str9;
        this.d0 = interfaceC0035Ai0;
        this.e0 = eu;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        QH0 qh0 = this.Q;
        boolean z = qh0.e;
        XO0 xo0 = this.R;
        return C3937eb1.b(this.S, this.T, this.U, this.V, qh0, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (EU) this.e0, this.P, z || !xo0.S, xo0.a(), false);
    }
}
