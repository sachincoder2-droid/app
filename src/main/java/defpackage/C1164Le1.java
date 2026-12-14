package defpackage;

import java.io.File;

/* JADX INFO: renamed from: Le1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1164Le1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2203Ve1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1164Le1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1164Le1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1164Le1 c1164Le1 = new C1164Le1(this.U, interfaceC4174fU);
        c1164Le1.T = obj;
        return c1164Le1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(15000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2203Ve1 c2203Ve1 = this.U;
        try {
            C7701se1 c7701se1 = C7701se1.a;
            EnumC1263Md1 enumC1263Md1B = C7701se1.b(C2203Ve1.b(c2203Ve1).size(), c2203Ve1.a, ((Boolean) c2203Ve1.j.a()).booleanValue(), false);
            if (enumC1263Md1B != EnumC1263Md1.HAVE_IT) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("MEMSEARCH fetch verdict=" + enumC1263Md1B.O);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
