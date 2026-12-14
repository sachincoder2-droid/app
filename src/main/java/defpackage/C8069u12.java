package defpackage;

/* JADX INFO: renamed from: u12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8069u12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C9141y12 S;
    public C5498kQ1 T;
    public long U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C9141y12 X;
    public final /* synthetic */ C5498kQ1 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8069u12(C9141y12 c9141y12, C5498kQ1 c5498kQ1, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c9141y12;
        this.Y = c5498kQ1;
        this.Z = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8069u12) r((InterfaceC4174fU) obj2, (C8337v12) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8069u12 c8069u12 = new C8069u12(this.X, this.Y, this.Z, interfaceC4174fU);
        c8069u12.W = obj;
        return c8069u12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9141y12 c9141y12;
        C5498kQ1 c5498kQ1;
        long j;
        C9141y12 c9141y13;
        XU xu = XU.O;
        int i = this.V;
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
        if (i == 0) {
            Gg3.i(obj);
            C8337v12 c8337v12 = (C8337v12) this.W;
            c9141y12 = this.X;
            C7801t12 c7801t12 = new C7801t12(c9141y12, c8337v12);
            C6060mX c6060mX = c9141y12.c;
            c5498kQ1 = this.Y;
            long j2 = c5498kQ1.O;
            EnumC1855Rv1 enumC1855Rv2 = c9141y12.d;
            long j3 = this.Z;
            float fC = c9141y12.c(enumC1855Rv2 == enumC1855Rv1 ? C5475kK2.b(j3) : C5475kK2.c(j3));
            this.W = c9141y12;
            this.S = c9141y12;
            this.T = c5498kQ1;
            this.U = j2;
            this.V = 1;
            c6060mX.getClass();
            obj = AbstractC5030if3.h(c6060mX.b, new C5792lX(fC, c6060mX, c7801t12, null), this);
            if (obj == xu) {
                return xu;
            }
            j = j2;
            c9141y13 = c9141y12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.U;
            c5498kQ1 = this.T;
            c9141y12 = this.S;
            c9141y13 = (C9141y12) this.W;
            Gg3.i(obj);
        }
        float fC2 = c9141y13.c(((Number) obj).floatValue());
        c5498kQ1.O = c9141y12.d == enumC1855Rv1 ? C5475kK2.a(fC2, 0.0f, 2, j) : C5475kK2.a(0.0f, fC2, 1, j);
        return UG2.a;
    }
}
