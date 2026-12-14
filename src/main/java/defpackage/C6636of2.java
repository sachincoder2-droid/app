package defpackage;

/* JADX INFO: renamed from: of2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6636of2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5034ig2 S;
    public final /* synthetic */ C3423cf2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6636of2(C5034ig2 c5034ig2, C3423cf2 c3423cf2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5034ig2;
        this.T = c3423cf2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6636of2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6636of2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zO;
        Gg3.i(obj);
        C5034ig2 c5034ig2 = this.S;
        C3423cf2 c3423cf2 = this.T;
        synchronized (c5034ig2.b) {
            try {
                zO = false;
                boolean z = c3423cf2.a == null && AbstractC2894ag3.b(c3423cf2.b, new C4767hg2(0, 0));
                if (!c5034ig2.c || !z) {
                    zO = Bb3.o(c5034ig2.a, AbstractC5386k03.d(c3423cf2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(zO);
    }
}
