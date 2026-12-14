package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Do, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0370Do extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0370Do(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0370Do) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0370Do c0370Do = new C0370Do(interfaceC4174fU, this.V, this.W, this.X, this.U);
        c0370Do.T = obj;
        return c0370Do;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        Context context = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1303Mn1 c1303Mn1 = C1303Mn1.P;
                executorC8203uX.getClass();
                PU puB = AbstractC1743Qt1.b(executorC8203uX, c1303Mn1);
                C0266Co c0266Co = new C0266Co(context, null);
                this.T = wu;
                this.S = 1;
                obj = AbstractC5030if3.h(puB, c0266Co, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C5911ly1 c5911ly1 = (C5911ly1) obj;
            interfaceC6123mk1.setValue(null);
            UG2 ug2 = UG2.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            InterfaceC6123mk1 interfaceC6123mk3 = this.W;
            if (c5911ly1 == null) {
                AbstractC9301yc3.d(interfaceC6123mk3, true);
                interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_backup_prepare_failed, new Object[0]));
            } else {
                AbstractC9301yc3.d(interfaceC6123mk3, false);
                C9620zo c9620zo = (C9620zo) c5911ly1.P;
                int i2 = c9620zo.a + c9620zo.b + c9620zo.c;
                interfaceC6123mk2.setValue(AbstractC8765wc3.g(context, R.plurals.settings_safety_backup_sharing, i2, String.valueOf(i2)));
                try {
                    context.startActivity((Intent) c5911ly1.O);
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) != null) {
                    interfaceC6123mk3.setValue(Boolean.TRUE);
                    interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_backup_no_share_app, new Object[0]));
                }
            }
            return ug2;
        } catch (Throwable th2) {
            interfaceC6123mk1.setValue(null);
            throw th2;
        }
    }
}
