package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Dr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0384Dr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0384Dr1(Context context, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0384Dr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0384Dr1 c0384Dr1 = new C0384Dr1(this.U, this.V, interfaceC4174fU);
        c0384Dr1.T = obj;
        return c0384Dr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            C0696Gr1 c0696Gr1 = C0696Gr1.a;
            if (!C0696Gr1.c(this.U)) {
                C7345rJ1.a.a(this.V);
                break;
            }
            this.T = wu;
            this.S = 1;
            if (R03.b(250L, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
