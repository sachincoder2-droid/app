package defpackage;

import android.view.Choreographer;

/* JADX INFO: renamed from: yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9297yc extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9297yc) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9297yc(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Choreographer.getInstance();
    }
}
