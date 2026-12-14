package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: nZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6337nZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ C8322uy1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6337nZ0(boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6337nZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6337nZ0(this.T, this.U, (InterfaceC6123mk1) this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T) {
                this.S = 1;
                if (R03.b(400L, this) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC1698Qi0.a;
        String str = "BLOCK shown kind=" + ((C9401z0) this.V.getValue()).a + " price=" + (this.W.h() > 0 ? "known" : "unknown");
        Context context = this.U;
        AbstractC1698Qi0.b(context, str);
        AbstractC1698Qi0.a(context);
        return UG2.a;
    }
}
