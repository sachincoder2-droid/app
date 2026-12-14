package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6262nG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6262nG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6262nG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6262nG1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        boolean zA = ((AbstractC6065mY0) c5730lH1.n.getValue()).a();
        UG2 ug2 = UG2.a;
        if (!zA) {
            return ug2;
        }
        c5730lH1.w(DX0.e);
        C5730lH1.S("queue leave");
        C7098qO1 c7098qO1 = c5730lH1.E;
        if (c7098qO1 != null && c5730lH1.F) {
            try {
                int iIncrementAndGet = c5730lH1.S.incrementAndGet();
                List list = KH1.a;
                c7098qO1.j(KH1.o(iIncrementAndGet));
            } catch (Throwable unused) {
            }
        }
        return ug2;
    }
}
