package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: renamed from: Mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1273Mg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1273Mg(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1273Mg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1273Mg(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0772Hk1 c0772Hk1 = WD1.a;
        List list = AbstractC3309cE1.a;
        return new Long(AbstractC3309cE1.a(WD1.f(this.S), System.currentTimeMillis(), SystemClock.elapsedRealtime()));
    }
}
