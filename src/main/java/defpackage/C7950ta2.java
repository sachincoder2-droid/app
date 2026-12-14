package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* JADX INFO: renamed from: ta2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7950ta2 {
    public static final C7950ta2 a = new C7950ta2();
    public static final C2544Yl2 b = U63.a(null);
    public static final C2544Yl2 c = U63.a(null);

    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:15:0x0055, B:21:0x006a, B:26:0x0074, B:20:0x0064, B:17:0x005d), top: B:48:0x0055, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, String str, long j, InterfaceC4174fU interfaceC4174fU) {
        C7682sa2 c7682sa2;
        Object nu1;
        String str2;
        String str3;
        long j2;
        Object nu2;
        if (interfaceC4174fU instanceof C7682sa2) {
            c7682sa2 = (C7682sa2) interfaceC4174fU;
            int i = c7682sa2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7682sa2.W = i - Integer.MIN_VALUE;
            } else {
                c7682sa2 = new C7682sa2(this, interfaceC4174fU);
            }
        } else {
            c7682sa2 = new C7682sa2(this, interfaceC4174fU);
        }
        Object obj = c7682sa2.U;
        XU xu = XU.O;
        int i2 = c7682sa2.W;
        if (i2 == 0) {
            Gg3.i(obj);
            b.i(str);
            Intent intentPutExtra = new Intent(context, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("open_route", "my_pictures");
            try {
                C3775e c3775e = C3775e.a;
                MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                if (mayaAccessibilityService2 != null) {
                    try {
                        mayaAccessibilityService2.startActivity(intentPutExtra);
                        nu2 = UG2.a;
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    if (!(nu2 instanceof NU1)) {
                        nu1 = "a11y";
                    } else {
                        context.startActivity(intentPutExtra);
                        nu1 = "service";
                    }
                } else {
                    context.startActivity(intentPutExtra);
                    nu1 = "service";
                }
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (OU1.a(nu1) != null) {
                nu1 = "failed";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            str2 = (String) nu1;
            str3 = str;
            j2 = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c7682sa2.T;
            String str4 = c7682sa2.S;
            String str5 = c7682sa2.R;
            Gg3.i(obj);
            str2 = str4;
            str3 = str5;
        }
        do {
            C2544Yl2 c2544Yl2 = c;
            if (AbstractC2894ag3.b(c2544Yl2.getValue(), str3) || System.currentTimeMillis() >= j2) {
                boolean zB = AbstractC2894ag3.b(c2544Yl2.getValue(), str3);
                if (!zB) {
                    C2544Yl2 c2544Yl3 = b;
                    if (AbstractC2894ag3.b(c2544Yl3.getValue(), str3)) {
                        c2544Yl3.i(null);
                    }
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("IMAGE show via=" + str2 + " on_screen=" + zB);
                return Boolean.valueOf(zB);
            }
            c7682sa2.R = str3;
            c7682sa2.S = str2;
            c7682sa2.T = j2;
            c7682sa2.W = 1;
        } while (R03.b(100L, c7682sa2) != xu);
        return xu;
    }
}
