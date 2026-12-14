package defpackage;

import android.content.SharedPreferences;
import java.util.Set;

/* JADX INFO: renamed from: Ia0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0835Ia0 {
    public static final H53 b = new H53(27);
    public static volatile C0835Ia0 c;
    public final SharedPreferences a;

    public C0835Ia0(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final Set a() {
        V50 v50 = V50.O;
        Set<String> stringSet = this.a.getStringSet("app_lock_pkgs", v50);
        return stringSet != null ? AbstractC6552oM.t0(stringSet) : v50;
    }

    public final EnumC0627Ga0 b() {
        C7191qj1 c7191qj1 = EnumC0627Ga0.Q;
        String string = this.a.getString("relock", null);
        c7191qj1.getClass();
        return C7191qj1.q(string);
    }

    public final void c(int i, int i2) {
        this.a.edit().putInt("hello_from", AbstractC9316yf3.i(i, 0, 23)).putInt("hello_to", AbstractC9316yf3.i(i2, 1, 24)).apply();
    }
}
