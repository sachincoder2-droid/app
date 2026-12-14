package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7545s4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7545s4(int i, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_boot_label, c7639sQ);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_boot_sub, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    AbstractC2904ai3.k(strI, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new I3(5, (C3639dU) this.R, interfaceC6123mk1, this.S), strI2, null, false, "behaviour.start_on_boot", c7639sQ, 1572864, 48);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_messages_tell_me, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                    AbstractC2904ai3.k(strI3, ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new I3(8, (C3639dU) this.R, interfaceC6123mk2, this.S), ((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? PU1.c(c7639sQ2, -38086772, R.string.settings_safety_messages_tell_me_on, c7639sQ2, false) : PU1.c(c7639sQ2, -37981589, R.string.settings_safety_messages_tell_me_off, c7639sQ2, false), null, false, "messages.alerts", c7639sQ2, 1572864, 48);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(C2527Yh1.b, 12, c7639sQ2, R.string.settings_safety_messages_mat_batao_note, c7639sQ2), null, null, c7639sQ2, 0, 6);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_core_maya_reels_toggle, c7639sQ3);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                    AbstractC2904ai3.k(strI4, ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new I3(9, (C3639dU) this.R, interfaceC6123mk3, this.S), ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? PU1.c(c7639sQ3, -1757364252, R.string.settings_core_maya_reels_on, c7639sQ3, false) : PU1.c(c7639sQ3, -1757267005, R.string.settings_core_maya_reels_off, c7639sQ3, false), null, false, "maya.reels_auto", c7639sQ3, 1572864, 48);
                }
                break;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_maya_updates_toggle, c7639sQ4);
                    InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                    AbstractC2904ai3.k(strI5, ((Boolean) interfaceC6123mk4.getValue()).booleanValue(), new I3(10, (C3639dU) this.R, interfaceC6123mk4, this.S), ((Boolean) interfaceC6123mk4.getValue()).booleanValue() ? PU1.c(c7639sQ4, -1755421854, R.string.settings_core_maya_updates_on, c7639sQ4, false) : PU1.c(c7639sQ4, -1755322623, R.string.settings_core_maya_updates_off, c7639sQ4, false), null, false, "maya.auto_update", c7639sQ4, 1572864, 48);
                }
                break;
        }
        return UG2.a;
    }
}
