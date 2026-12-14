package defpackage;

import java.util.Collections;

/* JADX INFO: renamed from: qU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7123qU2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C7658sU2 T;
    public final /* synthetic */ Z10 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7123qU2(C7658sU2 c7658sU2, Z10 z10, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7658sU2;
        this.U = z10;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7123qU2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7123qU2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3520d20 c3520d20 = C7658sU2.o;
            this.T.getClass();
            C3520d20 c3520d21 = C7658sU2.o;
            Y10 y10 = (Y10) this.U;
            this.S = 1;
            c3520d21.getClass();
            obj = c3520d21.a((C4682hN) y10.c, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return Collections.singletonList(obj);
    }
}
