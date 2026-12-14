package defpackage;

/* JADX INFO: renamed from: Ve0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2202Ve0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ int S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2202Ve0) r((InterfaceC4174fU) obj2, Integer.valueOf(((Number) obj).intValue()))).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2202Ve0 c2202Ve0 = new C2202Ve0(2, interfaceC4174fU);
        c2202Ve0.S = ((Number) obj).intValue();
        return c2202Ve0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(this.S > 0);
    }
}
