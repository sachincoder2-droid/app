package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: vE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8397vE1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8397vE1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8397vE1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8397vE1 c8397vE1 = new C8397vE1(this.T, interfaceC4174fU);
        c8397vE1.S = obj;
        return c8397vE1;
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
            if (re1 == null || !re1.a(System.currentTimeMillis()) || AbstractC2894ag3.b(C8933xE1.h(), AE1.c)) {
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
