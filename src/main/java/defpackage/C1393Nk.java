package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1393Nk extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1393Nk(Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1393Nk) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1393Nk c1393Nk = new C1393Nk(this.T, this.U, interfaceC4174fU);
        c1393Nk.S = obj;
        return c1393Nk;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        List listV;
        Gg3.i(obj);
        Context context = this.T;
        long j = this.U;
        try {
            C8819wo2 c8819wo2P = C8819wo2.f.p(context);
            synchronized (c8819wo2P.d) {
                c8819wo2P.d();
                listV = C7057qE0.v((ArrayList) c8819wo2P.e, j);
            }
            nu1 = R63.b(24, j, listV);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
