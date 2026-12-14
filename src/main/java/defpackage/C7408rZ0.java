package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: rZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7408rZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7408rZ0(boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = context;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7408rZ0 c7408rZ0 = (C7408rZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7408rZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7408rZ0(this.S, this.T, (InterfaceC6123mk1) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        char c = C0.a;
        if (C0.a((C9401z0) this.U.getValue(), this.S)) {
            GD0 gd0 = MayaForegroundService.T5;
            Context context = this.T;
            C9401z0 c9401z0 = (C9401z0) MayaForegroundService.q7.getValue();
            try {
                nu1 = Boolean.valueOf(WM0.w.v(context.getApplicationContext()).s());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (C0.a(c9401z0, ((Boolean) nu1).booleanValue()) && MayaForegroundService.q7.h(c9401z0, C9401z0.d)) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("ACCESS block dropped kind=" + c9401z0.a + " reason=licence-verified-since");
            }
        }
        return UG2.a;
    }
}
