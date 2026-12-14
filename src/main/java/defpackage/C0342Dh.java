package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0342Dh extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ CD1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0342Dh(Context context, String str, CD1 cd1, Context context2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = cd1;
        this.W = context2;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0342Dh) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0342Dh(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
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
        Boolean bool = Boolean.FALSE;
        this.X.setValue(bool);
        Context context = this.W;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        if (zBooleanValue) {
            C1381Nh c1381Nh = C1381Nh.O;
            C1381Nh.e();
            this.Y.setValue(bool);
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_pin_changed, new Object[0]));
        } else {
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_pin_save_failed, new Object[0]));
        }
        return UG2.a;
    }
}
