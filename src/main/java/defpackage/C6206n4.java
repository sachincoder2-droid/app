package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6206n4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6206n4(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.T = interfaceC6123mk2;
        this.S = context;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_media_label, c7639sQ);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_media_sub, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    C3639dU c3639dU = (C3639dU) this.R;
                    InterfaceC6123mk1 interfaceC6123mk2 = this.T;
                    Context context = this.S;
                    AbstractC2904ai3.k(strI, zBooleanValue, new C5670l4(c3639dU, interfaceC6123mk1, interfaceC6123mk2, context, 0), strI2, null, false, "behaviour.media_mode", c7639sQ, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    String strI3 = AbstractC5952m63.i(R.string.settings_core_adv_bt_mic_label, c7639sQ);
                    String strI4 = AbstractC5952m63.i(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? R.string.settings_core_adv_bt_mic_sub : R.string.settings_core_adv_bt_mic_sub_off, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.U;
                    AbstractC2904ai3.k(strI3, ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new I3(4, c3639dU, interfaceC6123mk3, context), strI4, null, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), "behaviour.bt_mic", c7639sQ, 1572864, 16);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_maya_call_announce, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk4.getValue()).booleanValue();
                    C3639dU c3639dU2 = (C3639dU) this.R;
                    Context context2 = this.S;
                    AbstractC2904ai3.k(strI5, zBooleanValue2, new I3(11, c3639dU2, interfaceC6123mk4, context2), null, null, false, "maya.call_announce", c7639sQ2, 1572864, 56);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    String strI6 = AbstractC5952m63.i(R.string.settings_core_maya_call_speaker, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk5 = this.T;
                    AbstractC2904ai3.k(strI6, ((Boolean) interfaceC6123mk5.getValue()).booleanValue(), new I3(12, c3639dU2, interfaceC6123mk5, context2), null, null, false, "maya.call_speaker", c7639sQ2, 1572864, 56);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    String strI7 = AbstractC5952m63.i(R.string.settings_core_maya_call_dial_speaker, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk6 = this.U;
                    AbstractC2904ai3.k(strI7, ((Boolean) interfaceC6123mk6.getValue()).booleanValue(), new I3(13, c3639dU2, interfaceC6123mk6, context2), null, null, false, "maya.dial_speaker", c7639sQ2, 1572864, 56);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6206n4(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = context;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
