package defpackage;

/* JADX INFO: renamed from: h12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4588h12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4588h12(long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4588h12 c4588h12 = (C4588h12) r((InterfaceC4174fU) obj2, (C8337v12) obj);
        UG2 ug2 = UG2.a;
        c4588h12.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4588h12 c4588h12 = new C4588h12(this.T, interfaceC4174fU);
        c4588h12.S = obj;
        return c4588h12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9141y12 c9141y12 = ((C8337v12) this.S).a;
        C9141y12.a(c9141y12, c9141y12.h, this.T, 1);
        return UG2.a;
    }
}
