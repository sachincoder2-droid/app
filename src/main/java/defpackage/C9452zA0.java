package defpackage;

/* JADX INFO: renamed from: zA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9452zA0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ float S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9452zA0) r((InterfaceC4174fU) obj2, Float.valueOf(((Number) obj).floatValue()))).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9452zA0 c9452zA0 = new C9452zA0(2, interfaceC4174fU);
        c9452zA0.S = ((Number) obj).floatValue();
        return c9452zA0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(this.S > 0.0f);
    }
}
