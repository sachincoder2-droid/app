package defpackage;

/* JADX INFO: renamed from: Rw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1860Rw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1860Rw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1860Rw2(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                this.S = 1;
                if (C2276Vw2.c(this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C2276Vw2.q.set(false);
            C2276Vw2 c2276Vw3 = C2276Vw2.a;
            if (C2276Vw2.m()) {
                C2276Vw2.i();
            }
            return UG2.a;
        } catch (Throwable th) {
            C2276Vw2.q.set(false);
            C2276Vw2 c2276Vw4 = C2276Vw2.a;
            if (C2276Vw2.m()) {
                C2276Vw2.i();
            }
            throw th;
        }
    }
}
