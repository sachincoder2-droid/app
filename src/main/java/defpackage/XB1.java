package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XB1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC4104fC1 Q;
    public final /* synthetic */ EnumC5004ia1 R;
    public final /* synthetic */ EnumC6382ni1 S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC3170bi1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XB1(EnumC4104fC1 enumC4104fC1, EnumC5004ia1 enumC5004ia1, EnumC6382ni1 enumC6382ni1, float f, InterfaceC3170bi1 interfaceC3170bi1, boolean z, String str, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = enumC4104fC1;
        this.R = enumC5004ia1;
        this.S = enumC6382ni1;
        this.T = f;
        this.U = interfaceC3170bi1;
        this.V = z;
        this.W = str;
        this.X = interfaceC0035Ai0;
        this.Y = jn;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Z | 1);
                String str = this.W;
                JN jn = (JN) this.Y;
                AbstractC3672db3.a(this.Q, this.R, this.S, this.T, this.U, this.V, str, this.X, jn, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.Z | 1);
                String str2 = this.W;
                JN jn2 = (JN) this.Y;
                AbstractC3672db3.a(this.Q, this.R, this.S, this.T, this.U, this.V, str2, this.X, jn2, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.Z | 1);
                String str3 = this.W;
                JN jn3 = (JN) this.Y;
                AbstractC3672db3.a(this.Q, this.R, this.S, this.T, this.U, this.V, str3, this.X, jn3, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.Z | 1);
                String str4 = this.W;
                JN jn4 = (JN) this.Y;
                AbstractC3672db3.a(this.Q, this.R, this.S, this.T, this.U, this.V, str4, this.X, jn4, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }
}
