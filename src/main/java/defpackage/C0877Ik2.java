package defpackage;

/* JADX INFO: renamed from: Ik2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0877Ik2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1396Nk2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0877Ik2(C1396Nk2 c1396Nk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1396Nk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C0877Ik2 c0877Ik2 = (C0877Ik2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c0877Ik2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0877Ik2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C1396Nk2 c1396Nk2 = this.S;
        if (!c1396Nk2.m) {
            c1396Nk2.m = true;
            c1396Nk2.c();
        }
        return UG2.a;
    }
}
