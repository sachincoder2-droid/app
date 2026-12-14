package defpackage;

/* JADX INFO: renamed from: v62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8362v62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8362v62(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8362v62 c8362v62 = (C8362v62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c8362v62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8362v62 c8362v62 = new C8362v62(this.T, interfaceC4174fU);
        c8362v62.S = obj;
        return c8362v62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        c3179bk1.e(S72.t, new Integer(0));
        if (this.T) {
            c3179bk1.e(S72.u, Boolean.TRUE);
            C3066bK1 c3066bK1 = S72.v;
            Integer num = (Integer) c3179bk1.c(c3066bK1);
            if ((num != null ? num.intValue() : 0) <= 0) {
                c3179bk1.e(c3066bK1, new Integer(1));
            }
        }
        return UG2.a;
    }
}
