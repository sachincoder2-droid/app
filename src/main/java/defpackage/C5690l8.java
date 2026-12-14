package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5690l8 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public Context T;
    public int U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5690l8(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5690l8) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5690l8(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        Context context;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            c0772Hk1 = C7833t8.h;
            Context context2 = this.V;
            this.S = c0772Hk1;
            this.T = context2;
            this.U = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            if (!C7833t8.s && (C7833t8.b.getValue() instanceof C8678wH2)) {
                C7833t8.s = true;
                try {
                    C7833t8 c7833t8 = C7833t8.a;
                    C7833t8.h(context).j();
                } catch (Exception e) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("AGENTIC unlock start: reading the sealed copy threw ".concat(e.getClass().getSimpleName()));
                }
            }
            c0772Hk1.f(null);
            return UG2.a;
        } catch (Throwable th) {
            c0772Hk1.f(null);
            throw th;
        }
    }
}
