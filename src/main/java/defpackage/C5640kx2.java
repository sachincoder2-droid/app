package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: kx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5640kx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5640kx2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5640kx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5640kx2 c5640kx2 = new C5640kx2(this.U, interfaceC4174fU);
        c5640kx2.T = obj;
        return c5640kx2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.U;
                C0509Ew2 c0509Ew2 = C0509Ew2.a;
                this.S = 1;
                if (c0509Ew2.b(context, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
