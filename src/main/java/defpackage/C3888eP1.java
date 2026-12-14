package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: eP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3888eP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3888eP1(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = context2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3888eP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3888eP1(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objG;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5124j2 c5124j2L = C5124j2.f.l(this.T);
            String str = (String) this.U.getValue();
            this.S = 1;
            objG = c5124j2L.g(str, this);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objG = ((OU1) obj).O;
        }
        Kf3.f(this.V, false);
        boolean z = !(objG instanceof NU1);
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        Context context = this.W;
        if (z) {
            this.X.setValue(Boolean.TRUE);
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, ((Q1) objG).a ? R.string.settings_safety_applock_rec_code_sent : R.string.settings_safety_applock_rec_code_no_mail, new Object[0]));
        }
        if (OU1.a(objG) != null) {
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_rec_offline, new Object[0]));
        }
        return UG2.a;
    }
}
