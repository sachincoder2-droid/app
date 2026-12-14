package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: a93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2755a93 {
    public static C6986pz0 a;

    public static void a(Context context) {
        String strJ;
        Iterator it;
        String str;
        String strC;
        Throwable th;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return;
        }
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 20);
        if (historicalProcessExitReasons.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_exits", 0);
        long j = sharedPreferences.getLong("last_ts", 0L);
        C4561gv1 c4561gv1G = C4561gv1.g.g(context);
        Iterator it2 = historicalProcessExitReasons.iterator();
        long j2 = j;
        while (it2.hasNext()) {
            ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(it2.next());
            long timestamp = applicationExitInfoD.getTimestamp();
            if (timestamp > j) {
                if (timestamp > j2) {
                    j2 = timestamp;
                }
                String strC2 = c(applicationExitInfoD.getReason());
                FU0 fu0 = new FU0();
                fu0.put("reason", c(applicationExitInfoD.getReason()));
                fu0.put("reason_code", String.valueOf(applicationExitInfoD.getReason()));
                fu0.put("importance", String.valueOf(applicationExitInfoD.getImportance()));
                fu0.put("pss_kb", String.valueOf(applicationExitInfoD.getPss()));
                fu0.put("status", String.valueOf(applicationExitInfoD.getStatus()));
                if (applicationExitInfoD.getReason() == 5 || applicationExitInfoD.getReason() == 2) {
                    List list = A80.a;
                    int status = applicationExitInfoD.getStatus();
                    switch (status) {
                        case 1:
                            strJ = "SIGHUP";
                            break;
                        case 2:
                            strJ = "SIGINT";
                            break;
                        case 3:
                            strJ = "SIGQUIT";
                            break;
                        case 4:
                            strJ = "SIGILL";
                            break;
                        case 5:
                            strJ = "SIGTRAP";
                            break;
                        case 6:
                            strJ = "SIGABRT";
                            break;
                        case 7:
                            strJ = "SIGBUS";
                            break;
                        case 8:
                            strJ = "SIGFPE";
                            break;
                        case 9:
                            strJ = "SIGKILL";
                            break;
                        case 10:
                        case 12:
                        case TYPE_ENUM_VALUE:
                        default:
                            strJ = AbstractC6494o8.j("signal_", status);
                            break;
                        case 11:
                            strJ = "SIGSEGV";
                            break;
                        case TYPE_UINT32_VALUE:
                            strJ = "SIGPIPE";
                            break;
                        case TYPE_SFIXED32_VALUE:
                            strJ = "SIGTERM";
                            break;
                    }
                    fu0.put("signal", strJ);
                }
                String description = applicationExitInfoD.getDescription();
                if (description != null) {
                }
                if (applicationExitInfoD.getReason() == 6 || applicationExitInfoD.getReason() == 5) {
                    try {
                        InputStream traceInputStream = applicationExitInfoD.getTraceInputStream();
                        if (traceInputStream != null) {
                            try {
                                byte[] bArr = new byte[524288];
                                int i = 0;
                                while (true) {
                                    if (i < 524288) {
                                        it = it2;
                                        try {
                                            int i2 = traceInputStream.read(bArr, i, 524288 - i);
                                            if (i2 > 0) {
                                                i += i2;
                                                it2 = it;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str = null;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                AbstractC8254uh3.a(traceInputStream, th);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        it = it2;
                                    }
                                }
                                try {
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                                    str = null;
                                    try {
                                        AbstractC8254uh3.a(traceInputStream, null);
                                        strC = A80.c(bArrCopyOf);
                                        if (AbstractC8011tn2.o(strC)) {
                                        }
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    str = null;
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                it = it2;
                            }
                        } else {
                            it = it2;
                            str = null;
                        }
                    } catch (Throwable unused2) {
                    }
                    strC = str;
                } else {
                    it = it2;
                    strC = null;
                }
                if (strC != null) {
                }
                fu0.put("app_version", "5.2.73");
                c4561gv1G.a(new C3223bv1(timestamp, "exit", strC2, (Boolean) null, fu0.b(), 24));
                it2 = it;
            }
        }
        if (j2 > j) {
            sharedPreferences.edit().putLong("last_ts", j2).apply();
        }
    }

    public static final C7710sg0 b(Context context) {
        return new C7710sg0(new C5273jb(context, 0), new C5809lb(Build.VERSION.SDK_INT >= 31 ? C1898Sg0.a.a(context) : 0));
    }

    public static String c(int i) {
        switch (i) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
                return "INIT_FAILURE";
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCE";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case 12:
                return "DEPENDENCY_DIED";
            case TYPE_UINT32_VALUE:
                return "OTHER";
            case TYPE_ENUM_VALUE:
                return "FREEZER";
            case TYPE_SFIXED32_VALUE:
                return "PACKAGE_STATE_CHANGE";
            case 16:
                return "PACKAGE_UPDATED";
            default:
                return AbstractC6494o8.j("UNKNOWN_", i);
        }
    }
}
