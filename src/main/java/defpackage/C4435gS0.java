package defpackage;

/* JADX INFO: renamed from: gS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4435gS0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HT0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4435gS0(HT0 ht0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ht0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4435gS0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4435gS0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2829aS0 c2829aS0;
        Gg3.i(obj);
        HT0 ht0 = this.S;
        synchronized (ht0.b) {
            try {
                c2829aS0 = ht0.c;
                if (c2829aS0 == null) {
                    C3440cj c3440cjB = X53.b(ht0.a, C7872tH0.t0);
                    ht0.d = X53.e(c3440cjB);
                    String str = c3440cjB.a;
                    if (str == null || (c2829aS0 = AbstractC6920pi3.a(str)) == null) {
                        c2829aS0 = new C2829aS0();
                    }
                    ht0.c = c2829aS0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2829aS0;
    }
}
