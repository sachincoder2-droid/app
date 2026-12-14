package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ EnumC4104fC1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L72(EnumC4104fC1 enumC4104fC1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = enumC4104fC1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        L72 l72 = (L72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        l72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        L72 l72 = new L72(this.T, this.U, interfaceC4174fU);
        l72.S = obj;
        return l72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        int iOrdinal = this.T.ordinal();
        String str = this.U;
        if (iOrdinal == 0) {
            c3179bk1.e(S72.i, str);
        } else if (iOrdinal == 1) {
            c3179bk1.e(S72.X, str);
        } else if (iOrdinal == 2) {
            c3179bk1.e(S72.Y, str);
        } else if (iOrdinal == 3) {
            c3179bk1.e(S72.Z, str);
        }
        return UG2.a;
    }
}
