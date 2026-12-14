package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0654Gh extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C5303jh Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0654Gh(Context context, String str, String str2, String str3, InterfaceC6123mk1 interfaceC6123mk1, C5303jh c5303jh, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = interfaceC6123mk1;
        this.Y = c5303jh;
        this.Z = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0654Gh) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0654Gh(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0550Fh c0550Fh = new C0550Fh(2, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c0550Fh, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UG2 ug2 = UG2.a;
        Context context = this.T;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        if (!zBooleanValue) {
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
            return ug2;
        }
        C5670l4 c5670l4 = new C5670l4((Object) this.Y, (Object) this.Z, (Object) context, interfaceC6123mk1, 2);
        AbstractC3553d83.a(context, this.U, this.V, this.W, c5670l4);
        return ug2;
    }
}
