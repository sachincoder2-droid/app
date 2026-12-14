package defpackage;

import java.util.Objects;

/* JADX INFO: renamed from: cS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3363cS extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AbstractC3631dS U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3363cS(AbstractC3631dS abstractC3631dS, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = abstractC3631dS;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3363cS) r((InterfaceC4174fU) obj2, (AL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3363cS c3363cS = new C3363cS(this.U, interfaceC4174fU);
        c3363cS.T = obj;
        return c3363cS;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            AL1 al1 = (AL1) this.T;
            AbstractC3631dS abstractC3631dS = this.U;
            C3096bS c3096bS = new C3096bS(abstractC3631dS, al1);
            AbstractC4434gS abstractC4434gS = abstractC3631dS.a;
            synchronized (abstractC4434gS.c) {
                try {
                    if (abstractC4434gS.d.add(c3096bS)) {
                        if (abstractC4434gS.d.size() == 1) {
                            abstractC4434gS.e = abstractC4434gS.a();
                            Ki3 ki3W = Ki3.w();
                            int i2 = AbstractC4702hS.a;
                            Objects.toString(abstractC4434gS.e);
                            ki3W.getClass();
                            abstractC4434gS.c();
                        }
                        c3096bS.a(abstractC4434gS.e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D1 d1 = new D1(23, this.U, c3096bS);
            this.S = 1;
            if (C4401gJ2.a(al1, d1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
