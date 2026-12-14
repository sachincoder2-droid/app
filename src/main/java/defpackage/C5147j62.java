package defpackage;

/* JADX INFO: renamed from: j62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5147j62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5147j62 c5147j62 = (C5147j62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c5147j62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5147j62 c5147j62 = new C5147j62(2, interfaceC4174fU);
        c5147j62.S = obj;
        return c5147j62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        c3179bk1.e(S72.t, new Integer(0));
        C3066bK1 c3066bK1 = S72.u;
        Boolean bool = Boolean.FALSE;
        c3179bk1.e(c3066bK1, bool);
        c3179bk1.e(S72.v, new Integer(0));
        c3179bk1.e(S72.w, new Long(0L));
        c3179bk1.e(S72.x, bool);
        c3179bk1.e(S72.y, bool);
        return UG2.a;
    }
}
