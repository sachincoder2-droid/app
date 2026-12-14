package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EG S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WE(EG eg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WE(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        HE he;
        Gg3.i(obj);
        EG eg = this.S;
        synchronized (eg.b) {
            try {
                he = eg.c;
                if (he == null) {
                    C3440cj c3440cjB = X53.b(eg.a, DG.Q);
                    eg.d = X53.e(c3440cjB);
                    String str = c3440cjB.a;
                    if (str == null || (he = AbstractC3434ch3.a(str)) == null) {
                        he = new HE();
                    }
                    eg.c = he;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return he;
    }
}
