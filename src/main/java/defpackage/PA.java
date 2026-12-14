package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PA extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8655wC S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PA(C8655wC c8655wC, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8655wC;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PA) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PA(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        IA ia;
        Gg3.i(obj);
        C8655wC c8655wC = this.S;
        synchronized (c8655wC.b) {
            try {
                C3440cj c3440cjB = X53.b(c8655wC.a, C9616zn.l0);
                c8655wC.c = X53.e(c3440cjB);
                String str = c3440cjB.a;
                if (str == null || (ia = AbstractC8249ug3.a(str)) == null) {
                    ia = new IA();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ia;
    }
}
