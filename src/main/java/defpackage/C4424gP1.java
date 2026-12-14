package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: renamed from: gP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4424gP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ CD1 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4424gP1(Context context, String str, CD1 cd1, InterfaceC0035Ai0 interfaceC0035Ai0, Context context2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = cd1;
        this.W = interfaceC0035Ai0;
        this.X = context2;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4424gP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4424gP1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk1 = WD1.a;
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.a, new VD1(this.U, this.V, this.T, null), this);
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
        Kf3.f(this.Y, false);
        if (zBooleanValue) {
            C1381Nh c1381Nh = C1381Nh.O;
            C1381Nh.e();
            File file = AbstractC3806e6.a;
            PU1.f("APPLOCK new pin after recovery via=", (String) this.Z.getValue());
            this.W.a();
        } else {
            this.a0.setValue(AbstractC8765wc3.h(this.X, R.string.settings_safety_applock_pin_save_failed, new Object[0]));
        }
        return UG2.a;
    }
}
