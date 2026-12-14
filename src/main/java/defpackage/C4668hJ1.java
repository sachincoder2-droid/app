package defpackage;

/* JADX INFO: renamed from: hJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4668hJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4668hJ1(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4668hJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4668hJ1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                AbstractC4621h80 abstractC4621h80B = C7345rJ1.b();
                C1303Mn1 c1303Mn1 = C1303Mn1.P;
                abstractC4621h80B.getClass();
                PU puB = AbstractC1743Qt1.b(abstractC4621h80B, c1303Mn1);
                C4400gJ1 c4400gJ1 = new C4400gJ1(this.T, null);
                this.S = 1;
                if (AbstractC5030if3.h(puB, c4400gJ1, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C7345rJ1.d.f(null);
            return UG2.a;
        } catch (Throwable th) {
            C7345rJ1.d.f(null);
            throw th;
        }
    }
}
