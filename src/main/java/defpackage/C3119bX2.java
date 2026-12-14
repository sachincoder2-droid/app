package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: bX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3119bX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3952ee1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3119bX2(Context context, C3952ee1 c3952ee1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c3952ee1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3119bX2 c3119bX2 = (C3119bX2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3119bX2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3119bX2 c3119bX2 = new C3119bX2(this.T, this.U, interfaceC4174fU);
        c3119bX2.S = obj;
        return c3119bX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zW;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        Gg3.i(obj);
        Context context = this.T;
        C3952ee1 c3952ee1 = this.U;
        try {
            C6630oe1 c6630oe1F = C6630oe1.r.f(context);
            long j = c3952ee1.a;
            synchronized (c6630oe1F.e) {
                List listG = c6630oe1F.g();
                zW = AbstractC8159uM.w(listG, new C1873Sa(11, j), true);
                if (zW) {
                    c6630oe1F.g.A(j);
                    c6630oe1F.k(listG);
                }
            }
            if (zW && (interfaceC0035Ai0 = c6630oe1F.n) != null) {
                interfaceC0035Ai0.a();
            }
            C2203Ve1.o.e(context).f();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
