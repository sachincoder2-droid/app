package defpackage;

/* JADX INFO: renamed from: Nn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1408Nn2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0265Cn2 S;
    public String T;
    public String U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C2240Vn2 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408Nn2(C2240Vn2 c2240Vn2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c2240Vn2;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1408Nn2) r((InterfaceC4174fU) obj2, (C0265Cn2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1408Nn2 c1408Nn2 = new C1408Nn2(this.X, this.Y, this.Z, interfaceC4174fU);
        c1408Nn2.W = obj;
        return c1408Nn2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2240Vn2 c2240Vn2;
        String str;
        C0265Cn2 c0265Cn2;
        String str2;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C0265Cn2 c0265Cn3 = (C0265Cn2) this.W;
            C2240Vn2 c2240Vn3 = this.X;
            this.W = c2240Vn3;
            this.S = c0265Cn3;
            String str3 = this.Y;
            this.T = str3;
            String str4 = this.Z;
            this.U = str4;
            this.V = 1;
            QE1 qe1 = (QE1) this.P.N(QE1.Q);
            String str5 = qe1 != null ? qe1.P : null;
            if (str5 == xu) {
                return xu;
            }
            c2240Vn2 = c2240Vn3;
            str = str4;
            c0265Cn2 = c0265Cn3;
            obj = str5;
            str2 = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str6 = this.U;
            String str7 = this.T;
            C0265Cn2 c0265Cn4 = this.S;
            C2240Vn2 c2240Vn4 = (C2240Vn2) this.W;
            Gg3.i(obj);
            str = str6;
            c2240Vn2 = c2240Vn4;
            str2 = str7;
            c0265Cn2 = c0265Cn4;
        }
        return C2240Vn2.e(c2240Vn2, c0265Cn2, str2, str, (String) obj, C7461rk0.p, false, 32);
    }
}
