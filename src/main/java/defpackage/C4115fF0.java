package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: fF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4115fF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4115fF0(Context context, C8428vM0 c8428vM0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c8428vM0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4115fF0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4115fF0(this.T, (C8428vM0) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C5185jF0 c5185jF0 = C5185jF0.a;
                Context context = this.T;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.U;
                this.S = 1;
                if (C5185jF0.a(context, (C8428vM0) interfaceC0035Ai0, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable th) {
            if (C5185jF0.f.compareAndSet(false, true)) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("ATTEST error detail=".concat(Ub3.f(th)));
            }
        }
        return UG2.a;
    }
}
