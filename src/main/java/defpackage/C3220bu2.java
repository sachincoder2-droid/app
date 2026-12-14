package defpackage;

import android.app.NotificationManager;

/* JADX INFO: renamed from: bu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3220bu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C3487cu2 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3220bu2(long j, C3487cu2 c3487cu2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = c3487cu2;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3220bu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3220bu2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2544Yl2 c2544Yl2;
        Object value;
        AbstractC8575vu2 c6968pu2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long jC = AbstractC9316yf3.c(this.T, 0L) + ((long) 250);
            this.S = 1;
            if (R03.b(jC, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3487cu2 c3487cu2 = this.U;
        AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) c3487cu2.b.getValue();
        boolean z = abstractC8575vu2 instanceof C7503ru2;
        FA fa = c3487cu2.d;
        String str = this.V;
        if (z && AbstractC2894ag3.b(((C7503ru2) abstractC8575vu2).a, str)) {
            c3487cu2.d(new C6432nu2(System.currentTimeMillis()));
            fa.d(System.currentTimeMillis());
            try {
                Object systemService = c3487cu2.a.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null) {
                    notificationManager.cancel(62100001);
                }
            } catch (Throwable unused) {
            }
        } else if ((abstractC8575vu2 instanceof C6968pu2) && AbstractC2894ag3.b(((C6968pu2) abstractC8575vu2).d, str)) {
            do {
                c2544Yl2 = c3487cu2.b;
                value = c2544Yl2.getValue();
                c6968pu2 = (AbstractC8575vu2) value;
                if (c6968pu2 instanceof C6968pu2) {
                    C6968pu2 c6968pu3 = (C6968pu2) c6968pu2;
                    if (AbstractC2894ag3.b(c6968pu3.d, str)) {
                        c6968pu2 = new C6968pu2(C5085is2.b, c6968pu3.b, c6968pu3.c, (String) null);
                    }
                }
            } while (!c2544Yl2.h(value, c6968pu2));
            fa.d(System.currentTimeMillis());
        }
        return UG2.a;
    }
}
