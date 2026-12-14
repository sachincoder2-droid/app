package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class TV extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ UV T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TV(UV uv, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = uv;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TV) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TV tv = new TV(this.T, interfaceC4174fU);
        tv.S = obj;
        return tv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        UV uv = this.T;
        SD0 sd0 = (SD0) uv.a.getAndSet(null);
        AtomicReference atomicReference = uv.a;
        SV sv = new SV(sd0, uv, null);
        boolean z = false;
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(wu, null, 0, sv, 3);
        while (!atomicReference.compareAndSet(null, c2020Tk2F)) {
            if (atomicReference.get() != null) {
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
