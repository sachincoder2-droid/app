package defpackage;

import java.time.LocalDate;
import java.util.Set;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: lQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5767lQ2 {
    public static final Set a = B52.i(4, 5, 6, 7);
    public static final Set b = B52.i(15, 16);
    public static final Set c = B52.i("woke", "watching", "not_used", "hotword_off");

    public static String a(long j, long j2) {
        return j <= 0 ? "never" : AbstractC1329Mu.f(AbstractC9316yf3.c(j2 - j, 0L) / 3600000, "h ago");
    }

    public static String b(C5499kQ2 c5499kQ2, long j) {
        if (c5499kQ2.v >= 2) {
            return "dismissed_out";
        }
        if (c5499kQ2.w == j) {
            return "dismissed_today";
        }
        return c5499kQ2.x == j ? "tapped_today" : "shown";
    }

    public static EnumC4697hQ2 c(C5499kQ2 c5499kQ2, long j, int i, boolean z, int i2) {
        long j2 = c5499kQ2.q;
        if (j2 == 0) {
            return EnumC4697hQ2.NEVER_ARMED;
        }
        if (c5499kQ2.t >= j2) {
            return EnumC4697hQ2.OFF;
        }
        if (!z) {
            return EnumC4697hQ2.ALIVE;
        }
        if (c5499kQ2.s == i) {
            if (!b.contains(Integer.valueOf(i2))) {
                if (Math.abs(c5499kQ2.r - j) > 120000) {
                    return EnumC4697hQ2.REBOOT;
                }
                if (a.contains(Integer.valueOf(i2))) {
                    return EnumC4697hQ2.CRASHED;
                }
                return i2 == 8 ? EnumC4697hQ2.PERMISSION : EnumC4697hQ2.KILLED;
            }
        }
        return EnumC4697hQ2.UPDATE;
    }

    public static String d(int i) {
        switch (i) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
            case 0:
                return "unknown";
            case 1:
                return "exit_self";
            case 2:
                return "signaled";
            case 3:
                return "low_memory";
            case 4:
                return "crash";
            case 5:
                return "crash_native";
            case 6:
                return "anr";
            case 7:
                return "init_failure";
            case 8:
                return "permission_change";
            case 9:
                return "excessive_resource_usage";
            case 10:
                return "user_requested";
            case 11:
                return "user_stopped";
            case 12:
                return "dependency_died";
            case TYPE_UINT32_VALUE:
                return "other";
            case TYPE_ENUM_VALUE:
                return "freezer";
            case TYPE_SFIXED32_VALUE:
                return "package_state_change";
            case 16:
                return "package_updated";
            default:
                return AbstractC6494o8.j("reason_", i);
        }
    }

    public static C5499kQ2 e(C5499kQ2 c5499kQ2, long j) {
        return C5499kQ2.a(c5499kQ2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, j, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 267911167);
    }

    public static boolean f(long j, long j2, long j3) {
        if (j > 0) {
            long j4 = j2 - j;
            if (0 <= j4 && j4 < j3) {
                return true;
            }
        }
        return false;
    }

    public static C5231jQ2 g(C5499kQ2 c5499kQ2, long j, long j2) {
        Object nu1;
        String str;
        C5499kQ2 c5499kQ2A = c5499kQ2.a == 0 ? C5499kQ2.a(c5499kQ2, j2, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 268435454) : c5499kQ2;
        long j3 = c5499kQ2A.b;
        String string = null;
        if (j3 == j) {
            return new C5231jQ2(c5499kQ2A, null);
        }
        if (j3 != Long.MIN_VALUE) {
            if (j3 == Long.MIN_VALUE) {
                str = "none";
            } else {
                try {
                    nu1 = LocalDate.ofEpochDay(j3).toString();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object objValueOf = String.valueOf(j3);
                if (nu1 instanceof NU1) {
                    nu1 = objValueOf;
                }
                str = (String) nu1;
            }
            StringBuilder sbB = AbstractC2868ab2.b("WAKE health day=", str, " wakes=");
            sbB.append(c5499kQ2A.c);
            sbB.append(" button=");
            sbB.append(c5499kQ2A.d);
            sbB.append(" mic_denied=");
            sbB.append(c5499kQ2A.e);
            sbB.append(" mic_busy=");
            sbB.append(c5499kQ2A.f);
            sbB.append(" silenced=");
            sbB.append(c5499kQ2A.g);
            sbB.append(" killed=");
            sbB.append(c5499kQ2A.h);
            sbB.append(" lease=");
            sbB.append(c5499kQ2A.i);
            string = sbB.toString();
        }
        return new C5231jQ2(C5499kQ2.a(c5499kQ2A, 0L, j, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 268434945), string);
    }

    public static String h(C4429gQ2 c4429gQ2) {
        String str;
        EnumC4161fQ2 enumC4161fQ2 = c4429gQ2.a;
        if (enumC4161fQ2 == null || (str = enumC4161fQ2.O) == null) {
            str = "none";
        }
        StringBuilder sbI = AbstractC6079mb1.i(str, "/");
        sbI.append(c4429gQ2.c);
        return sbI.toString();
    }
}
