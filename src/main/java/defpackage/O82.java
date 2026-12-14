package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class O82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public S72 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ GA0 V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O82(Context context, GA0 ga0, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = ga0;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((O82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new O82(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        S72 s72;
        boolean z;
        XU xu = XU.O;
        switch (this.T) {
            case 0:
                Gg3.i(obj);
                Context applicationContext = this.U.getApplicationContext();
                C3809e62 c3809e62 = S72.g;
                S72 s72D = c3809e62.d(applicationContext);
                try {
                    switch (this.V.ordinal()) {
                        case 0:
                            boolean z2 = this.W;
                            this.T = 1;
                            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new T62(z2, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 1:
                            C0402Dw c0402Dw = C0402Dw.a;
                            C0402Dw.m(applicationContext, this.W);
                            return UG2.a;
                        case 2:
                            C0402Dw c0402Dw2 = C0402Dw.a;
                            applicationContext.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).edit().putBoolean("speaker_after_dial", this.W).apply();
                            return UG2.a;
                        case 3:
                            try {
                                applicationContext.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putBoolean("auto_download", this.W).apply();
                                break;
                            } catch (Throwable unused) {
                            }
                            if (this.W) {
                                AbstractC5030if3.f(P82.a, null, 0, new N82(applicationContext, null), 3);
                            }
                            return UG2.a;
                        case 4:
                            C4428gQ1 c4428gQ1 = C4428gQ1.a;
                            boolean z3 = this.W;
                            Context applicationContext2 = applicationContext.getApplicationContext();
                            applicationContext2.getSharedPreferences("maya_reels", 0).edit().putBoolean("auto_scroll", z3).remove("auto_scroll_checked_day").putBoolean("auto_scroll_default_off_v1", true).apply();
                            if (z3) {
                                c4428gQ1.h(applicationContext2);
                            } else {
                                if (C4428gQ1.f()) {
                                    C3775e c3775e = C3775e.a;
                                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                                    if (AbstractC2894ag3.b(mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null, "com.instagram.android")) {
                                        AbstractC5030if3.f(C4428gQ1.b, null, 0, new C3357cQ1(applicationContext2, null), 3);
                                    }
                                }
                                if (!C4428gQ1.d(applicationContext2)) {
                                    c4428gQ1.i("auto scroll turned off");
                                }
                            }
                            return UG2.a;
                        case 5:
                            applicationContext.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).edit().putBoolean("announce_whatsapp", this.W).apply();
                            return UG2.a;
                        case 6:
                            boolean z4 = this.W;
                            this.T = 2;
                            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new C3547d72(z4, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 7:
                            boolean z5 = this.W;
                            this.T = 3;
                            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new C3012b72(z5, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 8:
                            boolean z6 = this.W;
                            this.S = s72D;
                            this.T = 4;
                            if (s72D.J(z6, this) == xu) {
                                return xu;
                            }
                            s72 = s72D;
                            z = this.W;
                            this.S = null;
                            this.T = 5;
                            if (Ue3.b(C3809e62.a(S72.g, s72.a), new I62(z, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 9:
                            boolean z7 = this.W;
                            this.T = 6;
                            if (s72D.Q(z7, this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 10:
                            C2544Yl2 c2544Yl2 = AbstractC8319ux2.a;
                            AbstractC8319ux2.c(applicationContext, this.W);
                            return UG2.a;
                        case 11:
                            boolean z8 = this.W;
                            this.T = 7;
                            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new C9439z72(z8, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case 12:
                            boolean z9 = this.W;
                            this.T = 8;
                            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new V62(z9, null), this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        case TYPE_UINT32_VALUE:
                            applicationContext.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).edit().putBoolean("use_bt_mic", this.W).apply();
                            return UG2.a;
                        default:
                            return UG2.a;
                    }
                } catch (Throwable unused2) {
                }
                break;
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
                Gg3.i(obj);
                return UG2.a;
            case 4:
                s72 = this.S;
                Gg3.i(obj);
                z = this.W;
                this.S = null;
                this.T = 5;
                if (Ue3.b(C3809e62.a(S72.g, s72.a), new I62(z, null), this) == xu) {
                    return xu;
                }
                return UG2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
