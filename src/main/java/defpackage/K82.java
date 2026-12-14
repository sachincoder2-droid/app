package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class K82 {
    public static final List a = AbstractC6820pM.i("user_name", "user_phone", "user_gender", "license_key");
    public static final List b = Collections.singletonList("license_last_verified");

    public static void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).edit();
            if (str2 == null || str2.length() == 0) {
                editorEdit.remove(str);
            } else {
                editorEdit.putString(str, str2);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static C3179bk1 b(Context context) {
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        C3179bk1 c3179bk1B = Te3.b(new AbstractC3333cK1[0]);
        if (context != null) {
            try {
                nu1 = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            SharedPreferences sharedPreferences = (SharedPreferences) nu1;
            if (sharedPreferences != null) {
                for (String str : a) {
                    try {
                        nu4 = sharedPreferences.getString(str, null);
                    } catch (Throwable th2) {
                        nu4 = new NU1(th2);
                    }
                    if (nu4 instanceof NU1) {
                        nu4 = null;
                    }
                    String str2 = (String) nu4;
                    if (str2 != null && str2.length() != 0) {
                        c3179bk1B.e(new C3066bK1(str), str2);
                    }
                }
                for (String str3 : b) {
                    try {
                        nu2 = Boolean.valueOf(sharedPreferences.contains(str3));
                    } catch (Throwable th3) {
                        nu2 = new NU1(th3);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj;
                    }
                    if (((Boolean) nu2).booleanValue()) {
                        try {
                            nu3 = Long.valueOf(sharedPreferences.getLong(str3, 0L));
                        } catch (Throwable th4) {
                            nu3 = new NU1(th4);
                        }
                        if (nu3 instanceof NU1) {
                            nu3 = null;
                        }
                        Long l = (Long) nu3;
                        if (l != null) {
                            c3179bk1B.e(new C3066bK1(str3), Long.valueOf(l.longValue()));
                        }
                    }
                }
            }
        }
        return c3179bk1B;
    }

    public static String c(Context context) {
        Object nu1;
        try {
            nu1 = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).getString("license_key", null);
            if (nu1 == null) {
                nu1 = "";
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }
}
