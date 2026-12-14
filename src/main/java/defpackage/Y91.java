package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class Y91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3937eb1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y91(C3937eb1 c3937eb1, int i) {
        super(2);
        this.P = i;
        this.Q = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z = true;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                long jLongValue = ((Number) obj2).longValue();
                C5930m21 c5930m21 = this.Q.c;
                boolean z2 = c5930m21.a.K4 > 0 && System.currentTimeMillis() - c5930m21.a.K4 <= 15000;
                FA fa = c5930m21.a.F2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (fa) {
                    if (!z2) {
                        z = false;
                    } else if (AbstractC8011tn2.o(str)) {
                        z = false;
                    } else if (700 > jLongValue || jLongValue >= 15001) {
                        z = false;
                    } else {
                        fa.c = str;
                        fa.b = jCurrentTimeMillis;
                    }
                }
                if (z) {
                    File file = AbstractC3806e6.a;
                    int length = str.length();
                    Object obj3 = c5930m21.a.q2;
                    if (obj3 == null) {
                        obj3 = "-";
                    }
                    AbstractC3806e6.c("EARS carried chars=" + length + " quiet_ms=" + jLongValue + " close=" + obj3);
                } else if (z2) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("EARS carried-turn dropped why=quiet quiet_ms=" + jLongValue);
                }
                return Boolean.valueOf(z);
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                C5930m21 c5930m22 = this.Q.c;
                c5930m22.getClass();
                GD0 gd0 = MayaForegroundService.T5;
                c5930m22.a.getClass();
                File file3 = AbstractC3806e6.a;
                AbstractC3806e6.c("STT gone why=" + ((EnumC7059qE2) obj) + " deepgram=" + zBooleanValue);
                return UG2.a;
            case 2:
                String str2 = (String) obj;
                long jLongValue2 = ((Number) obj2).longValue();
                C3937eb1 c3937eb1 = this.Q;
                long jC0 = c3937eb1.g0.c0();
                return Boolean.valueOf(jLongValue2 > 0 && jC0 > 0 && jLongValue2 <= jC0 + 800 && C3937eb1.o(c3937eb1, str2, false));
            case 3:
                MayaForegroundService mayaForegroundService = this.Q.c.a;
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new F41(mayaForegroundService, (J7) obj, (String) obj2, null), 3);
                return UG2.a;
            default:
                String str3 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                C3937eb1 c3937eb2 = this.Q;
                c3937eb2.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                c3937eb2.r.b(jCurrentTimeMillis2, str3);
                c3937eb2.s.a(jCurrentTimeMillis2, false);
                H7 h7 = c3937eb2.Z;
                if (h7 != null && c3937eb2.v) {
                    AbstractC5030if3.f(c3937eb2.l, null, 0, new C2395Xa1(c3937eb2, zBooleanValue2, str3, h7, null), 3);
                }
                return UG2.a;
        }
    }
}
