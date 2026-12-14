package defpackage;

/* JADX INFO: renamed from: x62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8898x62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8898x62 c8898x62 = (C8898x62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c8898x62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8898x62 c8898x62 = new C8898x62(2, interfaceC4174fU);
        c8898x62.S = obj;
        return c8898x62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        C3066bK1 c3066bK1 = S72.B;
        Boolean bool = Boolean.TRUE;
        c3179bk1.e(c3066bK1, bool);
        c3179bk1.e(S72.G, bool);
        c3179bk1.e(S72.E, Boolean.FALSE);
        c3179bk1.e(S72.C, bool);
        return UG2.a;
    }
}
