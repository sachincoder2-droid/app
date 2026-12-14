package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: mX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6063mX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ CL1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6063mX2(Context context, CL1 cl1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = cl1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6063mX2 c6063mX2 = (C6063mX2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6063mX2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6063mX2 c6063mX2 = new C6063mX2(this.T, this.U, interfaceC4174fU);
        c6063mX2.S = obj;
        return c6063mX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.T;
        CL1 cl1 = this.U;
        try {
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context);
            String str = cl1.a;
            synchronized (c2203Ve1E.e) {
                LJ2 lj2H = c2203Ve1E.h();
                List list = GL1.a;
                c2203Ve1E.j(LJ2.a(lj2H, new BL1(PU0.h(str, lj2H.a.a)), null, null, null, null, 46));
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
