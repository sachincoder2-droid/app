package defpackage;

/* JADX INFO: renamed from: f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4079f7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ H7 S;
    public final /* synthetic */ C8711wQ T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4079f7(H7 h7, C8711wQ c8711wQ, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = h7;
        this.T = c8711wQ;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4079f7 c4079f7 = (C4079f7) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4079f7.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4079f7(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        H7.E(this.S, this.T, this.U);
        return UG2.a;
    }
}
