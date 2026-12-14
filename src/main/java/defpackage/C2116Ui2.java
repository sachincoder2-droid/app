package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: Ui2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2116Ui2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2116Ui2(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    E80.a.a(0, c7639sQ, null, ((Boolean) this.Q.getValue()).booleanValue());
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(AbstractC2894ag3.b((String) this.Q.getValue(), "gemini") ? R.string.settings_voice_subagents_key_gemini_hint : R.string.settings_voice_common_api_key_hint, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String str = (String) this.Q.getValue();
                    if (AbstractC2894ag3.b(str, "gemini")) {
                        i = R.string.settings_voice_subagents_model_gemini_hint;
                    } else {
                        i = AbstractC2894ag3.b(str, "anthropic") ? R.string.settings_voice_subagents_model_claude_hint : R.string.settings_voice_common_model_id_hint;
                    }
                    DA2.b(AbstractC5952m63.i(i, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    c7639sQ4.b0(232347014);
                    Object objQ = c7639sQ4.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C9176y82(this.Q, 29);
                        c7639sQ4.l0(objQ);
                    }
                    c7639sQ4.r(false);
                    IH.g((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, AbstractC9511zP.c, c7639sQ4, 805306374, 510);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    c7639sQ5.b0(2019908795);
                    Object objQ2 = c7639sQ5.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new C5372jx2(this.Q, 16);
                        c7639sQ5.l0(objQ2);
                    }
                    c7639sQ5.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, UP.o, c7639sQ5, 805306374, 510);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    c7639sQ6.b0(-34789509);
                    Object objQ3 = c7639sQ6.Q();
                    if (objQ3 == C6300nQ.a) {
                        objQ3 = new C5372jx2(this.Q, 18);
                        c7639sQ6.l0(objQ3);
                    }
                    c7639sQ6.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ3, null, false, null, null, null, null, null, null, UP.q, c7639sQ6, 805306374, 510);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    c7639sQ7.b0(-35016070);
                    Object objQ4 = c7639sQ7.Q();
                    if (objQ4 == C6300nQ.a) {
                        objQ4 = new C5372jx2(this.Q, 23);
                        c7639sQ7.l0(objQ4);
                    }
                    c7639sQ7.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ4, null, false, null, null, null, null, null, null, UP.i, c7639sQ7, 805306374, 510);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    c7639sQ8.b0(-34953217);
                    Object objQ5 = c7639sQ8.Q();
                    if (objQ5 == C6300nQ.a) {
                        objQ5 = new C5372jx2(this.Q, 25);
                        c7639sQ8.l0(objQ5);
                    }
                    c7639sQ8.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ5, null, false, null, null, null, null, null, null, UP.k, c7639sQ8, 805306374, 510);
                }
                break;
            default:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    c7639sQ9.b0(-34922818);
                    Object objQ6 = c7639sQ9.Q();
                    if (objQ6 == C6300nQ.a) {
                        objQ6 = new C5372jx2(this.Q, 27);
                        c7639sQ9.l0(objQ6);
                    }
                    c7639sQ9.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ6, null, false, null, null, null, null, null, null, UP.m, c7639sQ9, 805306374, 510);
                }
                break;
        }
        return UG2.a;
    }
}
