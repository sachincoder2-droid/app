package defpackage;

/* JADX INFO: renamed from: w70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8633w70 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9169y70 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8633w70(C9169y70 c9169y70, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9169y70;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8633w70 c8633w70 = (C8633w70) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8633w70.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8633w70(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.e();
        return UG2.a;
    }
}
