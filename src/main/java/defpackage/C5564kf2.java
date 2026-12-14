package defpackage;

/* JADX INFO: renamed from: kf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5564kf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5034ig2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5564kf2(C5034ig2 c5034ig2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5034ig2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5564kf2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5564kf2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3423cf2 c3423cf2;
        Gg3.i(obj);
        C5034ig2 c5034ig2 = this.S;
        synchronized (c5034ig2.b) {
            try {
                C3440cj c3440cjB = X53.b(c5034ig2.a, C5395k22.s0);
                c5034ig2.c = X53.e(c3440cjB);
                String str = c3440cjB.a;
                if (str == null || (c3423cf2 = AbstractC5386k03.c(str)) == null) {
                    c3423cf2 = new C3423cf2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3423cf2;
    }
}
