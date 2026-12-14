package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: Bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0162Bo extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0162Bo(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC9301yc3.e(AbstractC5952m63.i(R.string.settings_safety_backup_count_memories, c7639sQ), ((Number) this.Q.getValue()).intValue(), AbstractC5952m63.i(R.string.settings_safety_backup_count_memories_hint, c7639sQ), c7639sQ, 0);
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    AbstractC9301yc3.e(AbstractC5952m63.i(R.string.settings_safety_backup_count_conversations, c7639sQ), ((Number) this.R.getValue()).intValue(), AbstractC5952m63.i(R.string.settings_safety_backup_count_conversations_hint, c7639sQ), c7639sQ, 0);
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    AbstractC9301yc3.e(AbstractC5952m63.i(R.string.settings_safety_backup_count_favorites, c7639sQ), ((Number) this.S.getValue()).intValue(), AbstractC5952m63.i(R.string.settings_safety_backup_count_favorites_hint, c7639sQ), c7639sQ, 0);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(C2527Yh1.b, 14, c7639sQ, R.string.settings_safety_backup_not_included, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_sos_chip_call, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    c7639sQ2.b0(1026040273);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = new C3819e82(interfaceC6123mk1, 10);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    AbstractC4321g13.e(strI, zBooleanValue, (InterfaceC0139Bi0) objQ, c7639sQ2, 384);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_sos_chip_sms, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
                    c7639sQ2.b0(1026043664);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C3819e82(interfaceC6123mk2, 11);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    AbstractC4321g13.e(strI2, zBooleanValue2, (InterfaceC0139Bi0) objQ2, c7639sQ2, 384);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.S;
                    boolean zBooleanValue3 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue();
                    c7639sQ2.b0(1026047829);
                    Object objQ3 = c7639sQ2.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C3819e82(interfaceC6123mk3, 12);
                        c7639sQ2.l0(objQ3);
                    }
                    c7639sQ2.r(false);
                    AbstractC4321g13.e("WhatsApp", zBooleanValue3, (InterfaceC0139Bi0) objQ3, c7639sQ2, 390);
                }
                break;
        }
        return UG2.a;
    }
}
