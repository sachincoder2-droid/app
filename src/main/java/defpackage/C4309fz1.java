package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: fz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4309fz1 {
    public static final C4309fz1 a = new C4309fz1();
    public static volatile SharedPreferences b;
    public static volatile boolean c;

    public static boolean c(Context context) {
        Object nu1;
        try {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_lock", 0);
            long epochDay = LocalDate.now().toEpochDay();
            if (sharedPreferences.getLong("enrol_note_day", -1L) != epochDay) {
                sharedPreferences.edit().putLong("enrol_note_day", epochDay).apply();
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static boolean i(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("pattern_configured", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void t(Context context, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_lock", 0).edit().putBoolean("pattern_configured", z).apply();
        } catch (Throwable unused) {
        }
    }

    public final boolean a(Context context) {
        return r(context) != null;
    }

    public final boolean b(Context context) {
        return h(context) && !j(context);
    }

    public final int d(Context context) {
        int i;
        SharedPreferences sharedPreferencesR = r(context);
        if (sharedPreferencesR == null || (i = sharedPreferencesR.getInt("fails", 0)) <= 0) {
            return 0;
        }
        long j = sharedPreferencesR.getLong("last_fail_at", 0L);
        if (j <= 0 || System.currentTimeMillis() - j <= 600000) {
            return i;
        }
        return 0;
    }

    public final C3773dz1 e(Context context) {
        String string;
        C3773dz1 c3773dz1;
        Float fValueOf;
        SharedPreferences sharedPreferencesR = r(context);
        C3773dz1 c3773dz2 = P53.a;
        if (sharedPreferencesR == null || (string = sharedPreferencesR.getString("grid", null)) == null) {
            return c3773dz2;
        }
        List listD0 = AbstractC5868ln2.d0(string, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            String string2 = AbstractC5868ln2.s0((String) it.next()).toString();
            try {
                fValueOf = RZ1.a.e(string2) ? Float.valueOf(Float.parseFloat(string2)) : null;
            } catch (NumberFormatException unused) {
            }
            if (fValueOf != null) {
                arrayList.add(fValueOf);
            }
        }
        if (arrayList.size() != 4) {
            return c3773dz2;
        }
        float fFloatValue = ((Number) arrayList.get(0)).floatValue();
        float fFloatValue2 = ((Number) arrayList.get(1)).floatValue();
        float fFloatValue3 = ((Number) arrayList.get(2)).floatValue();
        float fFloatValue4 = ((Number) arrayList.get(3)).floatValue();
        C3773dz1 c3773dz3 = new C3773dz1(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4);
        if (!c3773dz3.c()) {
            return c3773dz2;
        }
        if (sharedPreferencesR.getBoolean("grid_real_screen", false)) {
            return c3773dz3;
        }
        int i = context.getResources().getDisplayMetrics().heightPixels;
        int i2 = Cf3.b(context).y;
        if (i <= 0 || i2 <= 0 || i >= i2) {
            c3773dz1 = c3773dz3;
        } else {
            float f = i / i2;
            c3773dz1 = new C3773dz1(fFloatValue, fFloatValue2 * f, fFloatValue3, fFloatValue4 * f);
        }
        if (!c3773dz1.c()) {
            c3773dz1 = c3773dz3;
        }
        sharedPreferencesR.edit().putString("grid", c3773dz1.a + "," + c3773dz1.b + "," + c3773dz1.c + "," + c3773dz1.d).putBoolean("grid_real_screen", true).apply();
        File file = AbstractC3806e6.a;
        StringBuilder sb = new StringBuilder("PATTERN calibration moved to the real screen: ");
        sb.append(c3773dz3);
        sb.append(" -> ");
        sb.append(c3773dz1);
        AbstractC3806e6.c(sb.toString());
        return c3773dz1;
    }

    public final boolean f(Context context) {
        return o(context).size() >= 4;
    }

    public final boolean g(Context context) {
        return q(context).length() > 0;
    }

    public final boolean h(Context context) {
        return i(context) && a(context) && k(context) && (f(context) || g(context));
    }

    public final boolean j(Context context) {
        return d(context) >= 3;
    }

    public final boolean k(Context context) {
        SharedPreferences sharedPreferencesR = r(context);
        return sharedPreferencesR != null && sharedPreferencesR.getBoolean("enabled", false);
    }

    public final long l(Context context) {
        SharedPreferences sharedPreferencesR;
        long jC = 0;
        if (j(context) && (sharedPreferencesR = r(context)) != null) {
            jC = AbstractC9316yf3.c((sharedPreferencesR.getLong("last_fail_at", 0L) + 600000) - System.currentTimeMillis(), 0L);
        }
        return AbstractC9316yf3.c((jC + 59999) / 60000, 1L);
    }

    public final void m(Context context) {
        SharedPreferences sharedPreferencesR = r(context);
        if (sharedPreferencesR == null) {
            return;
        }
        int iD = d(context) + 1;
        sharedPreferencesR.edit().putInt("fails", iD).putLong("last_fail_at", System.currentTimeMillis()).apply();
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.u("PATTERN failed (", iD, "/3 consecutive)");
    }

    public final void n(Context context) {
        SharedPreferences sharedPreferencesR = r(context);
        if (sharedPreferencesR == null || sharedPreferencesR.getInt("fails", 0) == 0) {
            return;
        }
        s(context);
    }

    public final List o(Context context) {
        SharedPreferences sharedPreferencesR = r(context);
        String string = sharedPreferencesR != null ? sharedPreferencesR.getString("pattern", null) : null;
        Q50 q50 = Q50.O;
        if (string == null || AbstractC8011tn2.o(string)) {
            return q50;
        }
        List listD0 = AbstractC5868ln2.d0(string, new char[]{'-', ',', ' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) it.next()).toString());
            if (numJ != null) {
                arrayList.add(numJ);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) it2.next()).intValue() - 1));
        }
        if (!(!arrayList2.isEmpty())) {
            return q50;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Number) it3.next()).intValue();
                if (iIntValue < 0 || iIntValue >= 9) {
                    return q50;
                }
            }
        }
        return arrayList2.size() == AbstractC6552oM.t0(arrayList2).size() ? arrayList2 : q50;
    }

    public final String p(Context context) {
        if (!a(context)) {
            return "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
        }
        if (!j(context)) {
            return null;
        }
        long jL = l(context);
        StringBuilder sbL = AbstractC0094Ax.l("Paused after 3 failed attempts. It resumes by itself in ", jL, " minute", jL == 1 ? "" : "s");
        sbL.append(" — the feature is still on. Either the phone's pattern or PIN changed, or the grid is in the wrong place. Test below to check now.");
        return sbL.toString();
    }

    public final String q(Context context) {
        List list = BD1.a;
        SharedPreferences sharedPreferencesR = r(context);
        String string = sharedPreferencesR != null ? sharedPreferencesR.getString("pin", null) : null;
        String string2 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        return BD1.a(string2) == null ? string2 : "";
    }

    public final SharedPreferences r(Context context) {
        Object nu1;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Object obj = null;
        if (c) {
            return null;
        }
        synchronized (this) {
            SharedPreferences sharedPreferences2 = b;
            if (sharedPreferences2 != null) {
                return sharedPreferences2;
            }
            if (c) {
                return null;
            }
            c = true;
            Context applicationContext = context.getApplicationContext();
            try {
                nu1 = EncryptedSharedPreferences.create(applicationContext, "maya_pattern_secure", new MasterKey.Builder(applicationContext).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA == null) {
                obj = nu1;
            } else {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("PATTERN store unavailable: " + thA.getMessage());
            }
            b = (SharedPreferences) obj;
            return b;
        }
    }

    public final void s(Context context) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences sharedPreferencesR = r(context);
        if (sharedPreferencesR == null || (editorEdit = sharedPreferencesR.edit()) == null || (editorPutInt = editorEdit.putInt("fails", 0)) == null || (editorPutLong = editorPutInt.putLong("last_fail_at", 0L)) == null) {
            return;
        }
        editorPutLong.apply();
    }

    public final void u(Context context, C3773dz1 c3773dz1) {
        SharedPreferences sharedPreferencesR;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        if (!c3773dz1.c() || (sharedPreferencesR = r(context)) == null || (editorEdit = sharedPreferencesR.edit()) == null) {
            return;
        }
        SharedPreferences.Editor editorPutString = editorEdit.putString("grid", c3773dz1.a + "," + c3773dz1.b + "," + c3773dz1.c + "," + c3773dz1.d);
        if (editorPutString == null || (editorPutBoolean = editorPutString.putBoolean("grid_real_screen", true)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public final EnumC4274fq2 v(Context context) {
        SharedPreferences sharedPreferencesR = r(context);
        EnumC4274fq2 enumC4274fq2 = null;
        String string = sharedPreferencesR != null ? sharedPreferencesR.getString("swipe_length", null) : null;
        for (EnumC4274fq2 enumC4274fq3 : EnumC4274fq2.values()) {
            if (AbstractC2894ag3.b(enumC4274fq3.O, string)) {
                enumC4274fq2 = enumC4274fq3;
                break;
            }
        }
        return enumC4274fq2 == null ? EnumC4274fq2.LONG : enumC4274fq2;
    }
}
