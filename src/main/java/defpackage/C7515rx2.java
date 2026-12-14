package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: rx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7515rx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7515rx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7515rx2(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List listQ0;
        Gg3.i(obj);
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        ArrayList arrayListU = C2276Vw2.u();
        ArrayList arrayList = C2276Vw2.x;
        synchronized (arrayList) {
            listQ0 = AbstractC6552oM.q0(arrayList);
        }
        return new C5911ly1(arrayListU, listQ0);
    }
}
