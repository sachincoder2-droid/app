package defpackage;

import androidx.compose.material3.a;

/* JADX INFO: loaded from: classes.dex */
public final class AB2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ DB2 T;
    public final /* synthetic */ float U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AB2(DB2 db2, float f, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = db2;
        this.U = f;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AB2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AB2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            DB2 db2 = this.T;
            C2505Yc c2505Yc = db2.f0;
            if (c2505Yc != null) {
                Float f = new Float(this.U);
                InterfaceC9302yd interfaceC9302yd = db2.d0 ? a.f : a.g;
                this.S = 1;
                obj = C2505Yc.c(c2505Yc, f, interfaceC9302yd, null, this, 12);
                if (obj == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        return UG2.a;
    }
}
