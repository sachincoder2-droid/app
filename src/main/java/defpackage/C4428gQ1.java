package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: renamed from: gQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4428gQ1 {
    public static final C4428gQ1 a = new C4428gQ1();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static volatile C2020Tk2 c;
    public static volatile C2020Tk2 d;

    /* JADX WARN: Code duplicated, block: B:103:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0304  */
    /* JADX WARN: Code duplicated, block: B:121:0x031d  */
    /* JADX WARN: Code duplicated, block: B:126:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f1 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #1 {, blocks: (B:29:0x00e3, B:31:0x00f1), top: B:126:0x00e3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x0152 A[LOOP:0: B:51:0x014a->B:53:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:60:0x0181  */
    /* JADX WARN: Code duplicated, block: B:64:0x0199  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:96:0x026f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r14v0, types: [gQ1] */
    /* JADX WARN: Type inference failed for: r14v1, types: [gQ1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [gQ1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [gQ1] */
    /* JADX WARN: Type inference failed for: r14v6, types: [gQ1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r21v1, types: [gQ1] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [gQ1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x02d7 -> B:104:0x02e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.WU r26, android.content.Context r27, defpackage.BB0 r28, defpackage.InterfaceC4174fU r29) {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4428gQ1.a(WU, android.content.Context, BB0, fU):java.lang.Object");
    }

    public static boolean c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_reels", 0);
        if (sharedPreferences.getBoolean("auto_scroll_default_off_v1", false)) {
            return sharedPreferences.getBoolean("auto_scroll", false);
        }
        sharedPreferences.edit().remove("auto_scroll").remove("auto_scroll_checked_day").putBoolean("auto_scroll_default_off_v1", true).apply();
        return false;
    }

    public static boolean d(Context context) {
        return context.getSharedPreferences("maya_reels", 0).getBoolean("skip_ads", true);
    }

    public static long e(C4428gQ1 c4428gQ1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c4428gQ1.getClass();
        return (jCurrentTimeMillis + ((long) TimeZone.getDefault().getOffset(jCurrentTimeMillis))) / 86400000;
    }

    public static boolean f() {
        List list = AbstractC4635hB0.a;
        return AbstractC4635hB0.m((EnumC5004ia1) MayaForegroundService.k6.O.getValue());
    }

    public final int b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_reels", 0);
        if (sharedPreferences.getLong("auto_scroll_attempts_day", -1L) == e(this)) {
            return sharedPreferences.getInt("auto_scroll_attempts", 0);
        }
        return 0;
    }

    public final void g(Context context, boolean z) {
        context.getSharedPreferences("maya_reels", 0).edit().putBoolean("skip_ads", z).apply();
        if (z) {
            h(context);
        } else {
            if (c(context)) {
                return;
            }
            i("turned off");
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void h(Context context) {
        boolean z;
        C2020Tk2 c2020Tk2 = c;
        if (c2020Tk2 != null) {
            z = c2020Tk2.c();
        }
        if (z) {
            return;
        }
        if (f()) {
            Context applicationContext = context.getApplicationContext();
            c = AbstractC5030if3.f(b, null, 0, new C3625dQ1(applicationContext, new BB0(applicationContext), null), 3);
            AbstractC3806e6.c("REELS ad skipper started");
        }
    }

    public final synchronized void i(String str) {
        C2020Tk2 c2020Tk2 = c;
        if (c2020Tk2 == null) {
            return;
        }
        c = null;
        c2020Tk2.g(null);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("REELS ad skipper stopped: ".concat(str));
    }

    public final synchronized void j(Context context) {
        C2020Tk2 c2020Tk2 = d;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            d = AbstractC5030if3.f(b, null, 0, new C4160fQ1(context.getApplicationContext(), null), 3);
        }
    }
}
