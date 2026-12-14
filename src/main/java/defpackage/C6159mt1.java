package defpackage;

/* JADX INFO: renamed from: mt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6159mt1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1396Nk2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6159mt1(C1396Nk2 c1396Nk2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1396Nk2;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6159mt1 c6159mt1 = (C6159mt1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6159mt1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6159mt1(this.S, (InterfaceC6123mk1) this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.c = ((Boolean) this.T.getValue()).booleanValue();
        return UG2.a;
    }
}
