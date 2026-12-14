package defpackage;

/* JADX INFO: renamed from: h62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4613h62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4613h62(int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4613h62 c4613h62 = (C4613h62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c4613h62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4613h62 c4613h62 = new C4613h62(this.T, interfaceC4174fU);
        c4613h62.S = obj;
        return c4613h62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        if (this.T == 1) {
            C3066bK1 c3066bK1 = S72.s;
            if (c3179bk1.c(c3066bK1) == null) {
                c3179bk1.e(c3066bK1, Boolean.TRUE);
            }
        }
        c3179bk1.e(S72.D, Boolean.TRUE);
        return UG2.a;
    }
}
