package defpackage;

import android.content.Context;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: kl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5590kl0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ OE1 U;
    public final /* synthetic */ ZoneId V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5590kl0(Context context, OE1 oe1, ZoneId zoneId, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = oe1;
        this.V = zoneId;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5590kl0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5590kl0 c5590kl0 = new C5590kl0(this.T, this.U, this.V, interfaceC4174fU);
        c5590kl0.S = obj;
        return c5590kl0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        OE1 oe1 = this.U;
        try {
            DateTimeFormatter dateTimeFormatter = AbstractC7465rl0.a;
            nu1 = AbstractC7465rl0.a(Rg3.W.s(context), oe1, System.currentTimeMillis(), this.V);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
