package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: wE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8665wE1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8665wE1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8665wE1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8665wE1 c8665wE1 = new C8665wE1(this.T, interfaceC4174fU);
        c8665wE1.S = obj;
        return c8665wE1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C8933xE1 c8933xE1 = C8933xE1.a;
        Context context = this.T;
        if (C8933xE1.d == null) {
            C8933xE1.d = context.getApplicationContext();
        }
        try {
            RE1 re1 = C8933xE1.e;
            if (re1 == null || !re1.a(System.currentTimeMillis())) {
                c8933xE1.e();
            } else {
                C8933xE1.a();
            }
        } catch (Throwable unused) {
        }
        C8933xE1 c8933xE2 = C8933xE1.a;
        return C8933xE1.h();
    }
}
