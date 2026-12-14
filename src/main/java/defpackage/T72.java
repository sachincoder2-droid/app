package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class T72 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ T72(HH0 hh0, HH0 hh1, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(3);
        this.P = i;
        this.Q = (InterfaceC0035Ai0) hh0;
        this.R = (InterfaceC0035Ai0) hh1;
        this.S = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.i(AbstractC6726p03.E(), AbstractC5952m63.i(R.string.settings_core_hub_email_title, c7639sQ), this.Q, null, AbstractC5952m63.i(R.string.settings_core_hub_email_sub, c7639sQ), null, 0L, false, "page.email", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.m(), AbstractC5952m63.i(R.string.settings_core_hub_messages_title, c7639sQ), this.R, null, AbstractC5952m63.i(R.string.settings_core_hub_messages_sub, c7639sQ), null, 0L, false, "page.messages", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.o0(), AbstractC5952m63.i(R.string.settings_core_hub_social_title, c7639sQ), this.S, null, AbstractC5952m63.i(R.string.settings_core_hub_social_sub, c7639sQ), null, 0L, false, "page.social", c7639sQ, 113246208, 104);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2904ai3.i(AbstractC6726p03.f(), AbstractC5952m63.i(R.string.settings_core_hub_advanced_title, c7639sQ2), this.Q, null, AbstractC5952m63.i(R.string.settings_core_hub_advanced_sub, c7639sQ2), null, 0L, false, "page.advanced", c7639sQ2, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.Q(), AbstractC5952m63.i(R.string.settings_core_hub_optional_title, c7639sQ2), this.R, null, AbstractC5952m63.i(R.string.settings_core_hub_optional_sub, c7639sQ2), null, 0L, false, "page.optional", c7639sQ2, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.g0(), AbstractC5952m63.i(R.string.settings_core_hub_battery_title, c7639sQ2), this.S, null, AbstractC5952m63.i(R.string.settings_core_hub_battery_sub, c7639sQ2), null, 0L, false, "page.battery", c7639sQ2, 113246208, 104);
                }
                break;
        }
        return UG2.a;
    }
}
