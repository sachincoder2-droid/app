package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LH extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ YJ1 P;
    public final /* synthetic */ InterfaceC0620Fy1 Q;
    public final /* synthetic */ AbstractC8032tt R;
    public final /* synthetic */ YJ1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ float U;
    public final /* synthetic */ float V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LH(YJ1 yj1, C1461Ob c1461Ob, EN0 en0, YJ1 yj2, boolean z, float f, float f2) {
        super(1);
        this.P = yj1;
        this.Q = c1461Ob;
        this.R = en0;
        this.S = yj2;
        this.T = z;
        this.U = f;
        this.V = f2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        YJ1 yj1 = this.P;
        if (yj1 != null) {
            AbstractC6647oh3.d(interfaceC2990b30, yj1);
        }
        InterfaceC2990b30.k(interfaceC2990b30, this.Q, this.R, 0.0f, null, 60);
        YJ1 yj2 = this.S;
        if (yj2 != null) {
            AbstractC6647oh3.d(interfaceC2990b30, yj2);
        }
        if (this.T) {
            float f = this.U;
            float f2 = f / 2.0f;
            long j = AbstractC8407vH.a;
            float f3 = -f2;
            long jA = R73.a(f3, f3);
            long jA2 = AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()) + f, C2088Ub2.b(interfaceC2990b30.d()) + f);
            float f4 = this.V + f2;
            InterfaceC2990b30.d0(interfaceC2990b30, j, jA, jA2, AbstractC6923pj1.a(f4, f4), new C8279un2(this.U, 0.0f, 0, 0, null, 30), 224);
        }
        return UG2.a;
    }
}
