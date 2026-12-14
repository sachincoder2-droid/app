package defpackage;

/* JADX INFO: renamed from: lS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5773lS0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HT0 S;
    public final /* synthetic */ C2829aS0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5773lS0(HT0 ht0, C2829aS0 c2829aS0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ht0;
        this.T = c2829aS0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5773lS0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5773lS0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zO;
        Gg3.i(obj);
        HT0 ht0 = this.S;
        C2829aS0 c2829aS0 = this.T;
        synchronized (ht0.b) {
            try {
                ht0.c = c2829aS0;
                zO = false;
                boolean z = c2829aS0.b == null && AbstractC2894ag3.b(c2829aS0.a, new GT0(0, 0));
                if (!ht0.d || !z) {
                    zO = Bb3.o(ht0.a, AbstractC6920pi3.b(c2829aS0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(zO);
    }
}
