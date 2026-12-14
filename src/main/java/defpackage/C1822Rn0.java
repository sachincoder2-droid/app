package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Rn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1822Rn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1822Rn0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1822Rn0 c1822Rn0 = (C1822Rn0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1822Rn0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1822Rn0 c1822Rn0 = new C1822Rn0(interfaceC4174fU, this.U, this.T);
        c1822Rn0.S = obj;
        return c1822Rn0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context context = this.U;
        String str = this.T;
        Gg3.i(obj);
        try {
            C2238Vn0 c2238Vn0 = C2238Vn0.a;
            AbstractC3946ed0.h(C2238Vn0.l(context, str));
        } catch (Throwable unused) {
        }
        C0561Fj2.g.f(str);
        synchronized (LZ1.d) {
            LZ1.f.remove(str);
            LZ1.g.remove(str);
        }
        C2238Vn0 c2238Vn1 = C2238Vn0.a;
        C2238Vn0.c(str, C2238Vn0.h(context, str));
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.v("GUARDIAN model ", str, " deleted");
        return UG2.a;
    }
}
