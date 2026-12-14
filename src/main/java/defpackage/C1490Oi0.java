package defpackage;

import android.content.Context;
import com.getmaya.android.telemetry.OpsUploader;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Oi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1490Oi0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1490Oi0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1490Oi0 c1490Oi0 = (C1490Oi0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1490Oi0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1490Oi0 c1490Oi0 = new C1490Oi0(this.T, interfaceC4174fU);
        c1490Oi0.S = obj;
        return c1490Oi0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C7781sx0 c7781sx0 = OpsUploader.V;
            Context context = this.T;
            if (C7781sx0.c(context)) {
                C0600Ft1 c0600Ft1 = new C0600Ft1(OpsUploader.class);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ((C9006xW2) c0600Ft1.b).g = timeUnit.toMillis(45L);
                if (Long.MAX_VALUE - System.currentTimeMillis() <= ((C9006xW2) c0600Ft1.b).g) {
                    throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!".toString());
                }
                ((C9006xW2) c0600Ft1.b).j = new C5504kS(2, false, false, false, false, -1L, -1L, AbstractC6552oM.t0(new LinkedHashSet()));
                new VV2(C5791lW2.n(context), "maya_ops_funnel_flush", 2, Collections.singletonList((C0704Gt1) c0600Ft1.b())).g();
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
