package defpackage;

/* JADX INFO: renamed from: Vy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2282Vy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282Vy0(C5646kz0 c5646kz0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2282Vy0 c2282Vy0 = (C2282Vy0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2282Vy0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2282Vy0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5646kz0.l(this.S, null, this.T, null, 5);
        return UG2.a;
    }
}
