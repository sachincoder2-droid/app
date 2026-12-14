package defpackage;

/* JADX INFO: renamed from: Cf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0233Cf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0233Cf2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0233Cf2 c0233Cf2 = new C0233Cf2(2, interfaceC4174fU);
        c0233Cf2.T = obj;
        return c0233Cf2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            this.T = wu;
            this.S = 1;
            obj = C1169Lf2.a.h(false, false, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((C0025Af2) obj).a == null) {
            try {
                C9203yF c9203yF = C9203yF.a;
                InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.y;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
        }
        return UG2.a;
    }
}
