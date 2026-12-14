package defpackage;

/* JADX INFO: renamed from: wI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8681wI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8681wI1) r((InterfaceC4174fU) obj2, (FW1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8681wI1 c8681wI1 = new C8681wI1(2, interfaceC4174fU);
        c8681wI1.S = obj;
        return c8681wI1;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Gg3.i(obj);
        FW1 fw1 = (FW1) this.S;
        if (fw1 != null) {
            GW1 gw1 = GW1.LOBBY;
            GW1 gw2 = fw1.h;
            if (gw2 == gw1 || gw2 == GW1.PLAYING) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
