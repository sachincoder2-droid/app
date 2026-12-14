package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ke3 {
    public static C6986pz0 a;

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static C0582Fp b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_battery_saver", 0);
            return new C0582Fp(sharedPreferences.getBoolean("enabled", false), sharedPreferences.getBoolean("keep_wake_word", true), sharedPreferences.getBoolean("keep_screen_awareness", false), sharedPreferences.getBoolean("keep_guardian_monitor", false), sharedPreferences.getBoolean("keep_character", false));
        } catch (Exception unused) {
            return new C0582Fp(false, true, false, false, false);
        }
    }

    public static C0686Gp c(Context context) {
        C0582Fp c0582FpB = b(context);
        boolean z = AbstractC3434ch3.a;
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        return new C0686Gp(c0582FpB, z, C2215Vh1.c());
    }

    public static void d(Context context, String str, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_battery_saver", 0).edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }

    public static String e(EnumC8410vH2 enumC8410vH2, boolean z, boolean z2) {
        String strC;
        if (enumC8410vH2.a()) {
            return null;
        }
        if (enumC8410vH2 == EnumC8410vH2.APP_LOCK_GUARDIAN_OFF) {
            if (!z) {
                C3302cC2 c3302cC2 = C3302cC2.a;
                strC = C3302cC2.c("appLockUnlockNoGuardian", new C5911ly1[0]);
                if (strC == null) {
                    strC = "Phone nahi khula. App Lock on hai: saved PIN sirf owner ki pehchani awaaz pe. Fingerprint se khol lo.";
                }
            } else {
                if (!z2) {
                    return null;
                }
                C3302cC2 c3302cC3 = C3302cC2.a;
                strC = C3302cC2.c("appLockUnlockNoGuardianRemind", new C5911ly1[0]);
                if (strC == null) {
                    strC = "Ek line me batao: App Lock on hai, saved PIN sirf owner ki pehchani awaaz pe daalti hoon.";
                }
            }
            return strC;
        }
        if (z) {
            if (enumC8410vH2.b() && z2) {
                return "Ek line me batao: 'Saved PIN/pattern main sirf aapki awaaz pe daalti hoon. Settings → Voice Guardian me apni awaaz register kar lo, phir main khud khol dungi.'";
            }
            return null;
        }
        if (enumC8410vH2.b()) {
            return "Phone nahi khula: fingerprint wali screen pe confirm nahi hua. Saved PIN/pattern main sirf owner ki awaaz pe daalti hoon - Settings → Voice Guardian me apni awaaz register kar lo.";
        }
        if (enumC8410vH2 == EnumC8410vH2.NO_RECOGNITION) {
            return "Phone nahi khula. Awaaz-pehchan abhi chal nahi rahi, isliye PIN khud nahi daala - fingerprint se khol lo.";
        }
        if (enumC8410vH2 == EnumC8410vH2.NOT_OWNER) {
            return "Sirf itna bolo: 'Ye phone sirf owner khol sakta hai.'";
        }
        return enumC8410vH2 == EnumC8410vH2.TWINS ? "Phone nahi khula: do saved awaazein ek jaisi hain, isliye PIN khud nahi daala - fingerprint se khol lo. Voice Guardian me doosri awaaz hata do, phir main pehchaan lungi." : "Phone nahi khula. Awaaz pakki nahi hui, isliye PIN khud nahi daala - fingerprint se khol lo, ya poora bolo: 'phone unlock karo'.";
    }
}
