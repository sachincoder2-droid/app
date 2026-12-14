package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1098Ko extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Uri U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098Ko(Context context, Uri uri, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = uri;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1098Ko) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1098Ko(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        Context context = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1303Mn1 c1303Mn1 = C1303Mn1.P;
                executorC8203uX.getClass();
                PU puB = AbstractC1743Qt1.b(executorC8203uX, c1303Mn1);
                C0994Jo c0994Jo = new C0994Jo(context, this.U, null);
                this.S = 1;
                obj = AbstractC5030if3.h(puB, c0994Jo, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            Object obj2 = ((OU1) obj).O;
            interfaceC6123mk1.setValue(null);
            AbstractC9352yo abstractC9352yo = (AbstractC9352yo) (obj2 instanceof NU1 ? null : obj2);
            boolean z = abstractC9352yo instanceof C9084xo;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            InterfaceC6123mk1 interfaceC6123mk3 = this.W;
            if (z) {
                AbstractC9301yc3.d(interfaceC6123mk3, false);
                C9084xo c9084xo = (C9084xo) abstractC9352yo;
                String strValueOf = String.valueOf(c9084xo.a.a);
                C9620zo c9620zo = c9084xo.a;
                interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_backup_saved, strValueOf, String.valueOf(c9620zo.b), String.valueOf(c9620zo.c)));
            } else if (abstractC9352yo instanceof C8816wo) {
                AbstractC9301yc3.d(interfaceC6123mk3, true);
                interfaceC6123mk2.setValue(((C8816wo) abstractC9352yo).a);
            } else if (abstractC9352yo == null) {
                AbstractC9301yc3.d(interfaceC6123mk3, true);
                interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_backup_save_failed, new Object[0]));
            }
            return UG2.a;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(null);
            throw th;
        }
    }
}
