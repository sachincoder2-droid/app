package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2718a21 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2718a21(MayaForegroundService mayaForegroundService, int i) {
        super(2);
        this.P = i;
        this.Q = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        H7 h7;
        String str = null;
        switch (this.P) {
            case 0:
                MayaForegroundService mayaForegroundService = this.Q;
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new D51(mayaForegroundService, (short[]) obj2, null), 3);
                return UG2.a;
            case 1:
                String str2 = (String) obj2;
                List list = AbstractC4640hC1.a;
                boolean zB = AbstractC4640hC1.b(this.Q.a3);
                String str3 = this.Q.h3;
                if (str3 == null) {
                    str3 = "Aoede";
                }
                String str4 = this.Q.i3;
                if (str4 == null) {
                    Map map = Q30.a;
                    if (str2.length() == 0) {
                        str2 = null;
                    }
                    String strA = Q30.a(str3, str2, zB);
                    if (strA != null) {
                        str3 = strA;
                    }
                } else {
                    str3 = str4;
                }
                Map map2 = Q30.a;
                C3937eb1 c3937eb1 = this.Q.P;
                if (c3937eb1 != null && (h7 = c3937eb1.Z) != null) {
                    str = h7.B0;
                }
                String str5 = zB ? "f" : "m";
                if (str == null || str.equals("live") || str.equals("gemini_tts")) {
                    return AbstractC1258Mc0.j("gemini:", str3, ":", str5);
                }
                if (AbstractC8011tn2.u(str, "hunter", false)) {
                    return AbstractC1258Mc0.j("hunter:", ZO2.a.a, ":", str5);
                }
                if (str.equals("openrouter")) {
                    return AbstractC1258Mc0.j("openrouter:", zB ? "nova" : "onyx", ":", str5);
                }
                return NK.g(str, "::", str5);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MayaForegroundService mayaForegroundService2 = this.Q;
                C3639dU c3639dU = mayaForegroundService2.O;
                AbstractC5030if3.f(c3639dU, null, 0, new D41(null, mayaForegroundService2, (String) obj2, zBooleanValue), 3);
                AbstractC5030if3.f(c3639dU, null, 0, new E41((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                return UG2.a;
        }
    }
}
