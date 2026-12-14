package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import java.io.File;

/* JADX INFO: renamed from: Mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1281Mi {
    public static final C1281Mi a = new C1281Mi();
    public static volatile long b;
    public static volatile long c;
    public static final C2544Yl2 d;
    public static final ZN1 e;

    static {
        C2544Yl2 c2544Yl2A = U63.a(Boolean.FALSE);
        d = c2544Yl2A;
        e = new ZN1(c2544Yl2A);
    }

    public static boolean b(Context context) {
        boolean z = MayaVoiceInteractionService.O;
        return T03.g(context) || T03.f(context);
    }

    public static C1385Ni e(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_assistant_nudge", 0);
            return new C1385Ni(sharedPreferences.getInt("blocked", 0), sharedPreferences.getLong("last_blocked_at", 0L), sharedPreferences.getLong("notice_at", 0L), sharedPreferences.getInt("notices", 0), sharedPreferences.getInt("dismissals", 0), sharedPreferences.getLong("tapped_at", 0L), sharedPreferences.getLong("card_traced_at", 0L), sharedPreferences.getLong("became_default_at", 0L), sharedPreferences.getLong("declined_at", 0L));
        } catch (Exception unused) {
            return new C1385Ni(0, 0L, 0L, 0, 0, 0L, 0L, 0L, 0L);
        }
    }

    public static void f(Context context, C1385Ni c1385Ni) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_assistant_nudge", 0).edit().putInt("blocked", c1385Ni.a).putLong("last_blocked_at", c1385Ni.b).putLong("notice_at", c1385Ni.c).putInt("notices", c1385Ni.d).putInt("dismissals", c1385Ni.e).putLong("tapped_at", c1385Ni.f).putLong("card_traced_at", c1385Ni.g).putLong("became_default_at", c1385Ni.h).putLong("declined_at", c1385Ni.i).apply();
        } catch (Throwable unused) {
        }
    }

    public final synchronized void a(Context context, String str) {
        C1385Ni c1385NiA = C1385Ni.a(e(context), 0, 0L, 0L, 0, 0, 0L, 0L, 0L, System.currentTimeMillis(), 255);
        f(context, c1385NiA);
        C2544Yl2 c2544Yl2 = d;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(28);
            }
        } catch (Throwable unused) {
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("ASSISTANT nudge declined via=" + str + " blocked=" + c1385NiA.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:4:0x000c, B:9:0x0022, B:15:0x004d, B:17:0x007e, B:21:0x0087, B:23:0x0095, B:29:0x00b6, B:31:0x00bc, B:33:0x00c2, B:35:0x00c6, B:37:0x00cc, B:28:0x00a1, B:52:0x00ea, B:54:0x00f2, B:56:0x00f6, B:58:0x0121, B:68:0x0139, B:64:0x012f), top: B:73:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:4:0x000c, B:9:0x0022, B:15:0x004d, B:17:0x007e, B:21:0x0087, B:23:0x0095, B:29:0x00b6, B:31:0x00bc, B:33:0x00c2, B:35:0x00c6, B:37:0x00cc, B:28:0x00a1, B:52:0x00ea, B:54:0x00f2, B:56:0x00f6, B:58:0x0121, B:68:0x0139, B:64:0x012f), top: B:73:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x012b  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:4:0x000c, B:9:0x0022, B:15:0x004d, B:17:0x007e, B:21:0x0087, B:23:0x0095, B:29:0x00b6, B:31:0x00bc, B:33:0x00c2, B:35:0x00c6, B:37:0x00cc, B:28:0x00a1, B:52:0x00ea, B:54:0x00f2, B:56:0x00f6, B:58:0x0121, B:68:0x0139, B:64:0x012f), top: B:73:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00f6, please report this as an issue */
    public final synchronized boolean c(Context context, SecurityException securityException, boolean z, boolean z2) {
        String str;
        String str2;
        boolean z3;
        synchronized (this) {
            try {
                int i = Build.VERSION.SDK_INT;
                if (AbstractC9028xb3.b(i, true, securityException.getMessage(), z, z2, false) == 1) {
                    return false;
                }
                boolean zB = b(context);
                int iB = AbstractC9028xb3.b(i, true, securityException.getMessage(), z, z2, zB);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iC = AbstractC0094Ax.C(iB);
                if (iC == 1) {
                    if (jCurrentTimeMillis - c >= 900000) {
                        c = jCurrentTimeMillis;
                        if (iB == 4) {
                            boolean z4 = MayaVoiceInteractionService.O;
                            str = " assistant=" + T03.g(context) + " vis=" + T03.f(context) + " visBound=" + MayaVoiceInteractionService.O;
                        } else {
                            str = "";
                        }
                        File file = AbstractC3806e6.a;
                        if (iB != 1) {
                            str2 = "not_this_rule";
                        } else if (iB != 2) {
                            str2 = "mic_not_granted";
                        } else if (iB != 3) {
                            str2 = "while_in_use";
                        } else {
                            if (iB == 4) {
                                throw null;
                            }
                            str2 = "while_in_use_as_assistant";
                        }
                        AbstractC3806e6.c("WAKE microphone promotion refused, kind=" + str2 + str + " (no assistant nudge)");
                    }
                } else {
                    if (iC == 2) {
                        C1385Ni c1385NiE = e(context);
                        C1385Ni c1385NiA = C1385Ni.a(c1385NiE, c1385NiE.a + 1, jCurrentTimeMillis, 0L, 0, 0, 0L, 0L, 0L, 0L, 508);
                        f(context, c1385NiA);
                        C2544Yl2 c2544Yl2 = d;
                        Boolean boolValueOf = Boolean.valueOf(AbstractC9028xb3.a(i, c1385NiA, jCurrentTimeMillis, zB) && c1385NiA.i == 0);
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, boolValueOf);
                        if (c1385NiA.a == 1 || jCurrentTimeMillis - b >= 900000) {
                            b = jCurrentTimeMillis;
                            File file2 = AbstractC3806e6.a;
                            AbstractC3806e6.c("WAKE blocked by while-in-use rule (not default assistant) count=" + c1385NiA.a);
                        }
                        if (AbstractC9028xb3.a(i, c1385NiA, jCurrentTimeMillis, zB) && c1385NiA.h == 0 && c1385NiA.e < 2 && c1385NiA.i == 0) {
                            long j = c1385NiA.c;
                            z3 = (j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0 || ((jCurrentTimeMillis - j) > 86400000L ? 1 : ((jCurrentTimeMillis - j) == 86400000L ? 0 : -1)) >= 0 || ((j - jCurrentTimeMillis) > 86400000L ? 1 : ((j - jCurrentTimeMillis) == 86400000L ? 0 : -1)) > 0;
                        }
                        return z3;
                    }
                    if (iC == 3) {
                        if (jCurrentTimeMillis - c >= 900000) {
                            c = jCurrentTimeMillis;
                            if (iB == 4) {
                                boolean z5 = MayaVoiceInteractionService.O;
                                str = " assistant=" + T03.g(context) + " vis=" + T03.f(context) + " visBound=" + MayaVoiceInteractionService.O;
                            } else {
                                str = "";
                            }
                            File file3 = AbstractC3806e6.a;
                            if (iB != 1) {
                                str2 = "not_this_rule";
                            } else if (iB != 2) {
                                str2 = "mic_not_granted";
                            } else if (iB != 3) {
                                str2 = "while_in_use";
                            } else {
                                if (iB == 4) {
                                    throw null;
                                }
                                str2 = "while_in_use_as_assistant";
                            }
                            AbstractC3806e6.c("WAKE microphone promotion refused, kind=" + str2 + str + " (no assistant nudge)");
                        }
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Context context, String str) {
        synchronized (this) {
            f(context, C1385Ni.a(e(context), 0, 0L, 0L, 0, 0, System.currentTimeMillis(), 0L, 0L, 0L, 223));
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("ASSISTANT nudge tapped via=".concat(str));
        boolean z = MayaVoiceInteractionService.O;
        T03.j(context);
    }
}
