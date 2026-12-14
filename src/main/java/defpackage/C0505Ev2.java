package defpackage;

/* JADX INFO: renamed from: Ev2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0505Ev2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ boolean S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0505Ev2) r((InterfaceC4174fU) obj2, bool)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0505Ev2 c0505Ev2 = new C0505Ev2(2, interfaceC4174fU);
        c0505Ev2.S = ((Boolean) obj).booleanValue();
        return c0505Ev2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(!this.S);
    }
}
