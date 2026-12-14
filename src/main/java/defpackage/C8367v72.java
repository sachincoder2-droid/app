package defpackage;

/* JADX INFO: renamed from: v72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8367v72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8367v72(int i, int i2, int i3, int i4, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.X = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8367v72 c8367v72 = (C8367v72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c8367v72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8367v72 c8367v72 = new C8367v72(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
        c8367v72.S = obj;
        return c8367v72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        int i = this.T;
        if (i > 0) {
            c3179bk1.e(S72.a0, new Integer(i));
        }
        int i2 = this.U;
        if (i2 > 0) {
            c3179bk1.e(S72.b0, new Integer(i2));
        } else {
            c3179bk1.d(S72.b0);
        }
        int i3 = this.V;
        if (i3 > 0) {
            c3179bk1.e(S72.c0, new Integer(i3));
        } else {
            c3179bk1.d(S72.c0);
        }
        int i4 = this.W;
        if (i4 > 0) {
            c3179bk1.e(S72.d0, new Integer(i4));
        } else {
            c3179bk1.d(S72.d0);
        }
        String str = this.X;
        if (!AbstractC8011tn2.o(str)) {
            c3179bk1.e(S72.e0, str);
        }
        return UG2.a;
    }
}
