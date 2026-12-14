package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class U31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C3937eb1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U31(Context context, MayaForegroundService mayaForegroundService, String str, C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = mayaForegroundService;
        this.W = str;
        this.X = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((U31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        U31 u31 = new U31(this.U, this.V, this.W, this.X, interfaceC4174fU);
        u31.T = obj;
        return u31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        String strH;
        String strB;
        String str;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                MayaForegroundService mayaForegroundService = this.V;
                String str2 = this.W;
                C3937eb1 c3937eb1 = this.X;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                OE1 oe1 = ((SE1) C8933xE1.c.O.getValue()).b;
                C7198ql0 c7198ql0C = AbstractC7465rl0.c(oe1, jCurrentTimeMillis, zoneIdSystemDefault);
                Context context = this.U;
                if (c7198ql0C == null) {
                    if (oe1 != null) {
                        DateTimeFormatter dateTimeFormatter = AbstractC6662ol0.a;
                        try {
                            ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(7315);
                        } catch (Throwable unused) {
                        }
                    }
                    return ug2;
                }
                int i2 = c7198ql0C.a;
                try {
                    C6930pl0 c6930pl0A = AbstractC7465rl0.a(Rg3.W.s(context), oe1, jCurrentTimeMillis, zoneIdSystemDefault);
                    int i3 = c6930pl0A.c;
                    File file = AbstractC3806e6.a;
                    String strO = AbstractC1258Mc0.o(i2);
                    Locale locale = Locale.ROOT;
                    AbstractC3806e6.c("GIFT ending left=" + strO.toLowerCase(locale) + " replies=" + i3 + " tasks=" + c6930pl0A.b + " min=" + c6930pl0A.d);
                    long j = context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getLong("told_for_until", 0L);
                    boolean z = i3 == 0;
                    long j2 = c7198ql0C.b;
                    if (!z && j != j2) {
                        context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).edit().putLong("told_for_until", j2).apply();
                        AbstractC6662ol0.a(context, c7198ql0C, c6930pl0A);
                        AbstractC3806e6.c("GIFT notice posted left=".concat(AbstractC1258Mc0.o(i2).toLowerCase(locale)));
                    }
                    long j3 = context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getLong("said_for_until", 0L);
                    if (!(i3 == 0) && j3 != j2) {
                        String strD = AbstractC7465rl0.d(c6930pl0A);
                        if (strD == null) {
                            return ug2;
                        }
                        GD0 gd0 = MayaForegroundService.T5;
                        mayaForegroundService.getClass();
                        C5911ly1 c5911ly1 = new C5911ly1("callName", AbstractC2795aJ2.b(str2));
                        int iC = AbstractC0094Ax.C(c7198ql0C.a);
                        if (iC != 0) {
                            long j4 = c7198ql0C.b;
                            if (iC == 1) {
                                strB = AbstractC7465rl0.b(j4, zoneIdSystemDefault);
                                str = "kal ";
                            } else {
                                if (iC != 2) {
                                    throw new C6288nN();
                                }
                                strB = AbstractC7465rl0.b(j4, zoneIdSystemDefault);
                                str = "aaj ";
                            }
                            strH = AbstractC1329Mu.h(str, strB);
                        } else {
                            strH = "2 din me";
                        }
                        String strI2 = MayaForegroundService.I2("serviceAgenticGiftEnding", c5911ly1, new C5911ly1("when", strH), new C5911ly1("account", strD));
                        if (strI2 == null) {
                            return ug2;
                        }
                        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
                        T31 t31 = new T31(mayaForegroundService, c3937eb1, strI2, c7198ql0C, null);
                        try {
                            this.S = 1;
                            if (AbstractC5030if3.h(c6946pp0, t31, this) == xu) {
                                return xu;
                            }
                        } catch (Throwable th) {
                            th = th;
                            nu1 = new NU1(th);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = ug2;
        } catch (Throwable th3) {
            th = th3;
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file2 = AbstractC3806e6.a;
            AbstractC1258Mc0.m("GIFT check failed: ", thA);
        }
        return ug2;
    }
}
