package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Xn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2447Xn1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2447Xn1(S72 s72, boolean z, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = z;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2447Xn1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2447Xn1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (Ue3.b(C3809e62.a(S72.g, this.T.a), new F62(this.U, null), this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        GD0 gd0 = MayaForegroundService.T5;
        GD0.e(this.V);
        return UG2.a;
    }
}
