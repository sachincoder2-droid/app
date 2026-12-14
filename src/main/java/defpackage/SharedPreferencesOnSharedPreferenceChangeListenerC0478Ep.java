package defpackage;

import android.content.SharedPreferences;
import java.util.Locale;

/* JADX INFO: renamed from: Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterfaceC0347Di0 b;

    public /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep(HH0 hh0, int i) {
        this.a = i;
        this.b = hh0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Object nu1;
        String string;
        switch (this.a) {
            case 0:
                ((InterfaceC0035Ai0) this.b).a();
                break;
            case 1:
                if (str != null && str.hashCode() == -1956664686 && str.equals("use_bt_mic")) {
                    ((InterfaceC0035Ai0) this.b).a();
                    break;
                }
                break;
            default:
                if (str != null && str.hashCode() == 3357091 && str.equals("mode")) {
                    EnumC4483gd1 enumC4483gd1 = null;
                    try {
                        nu1 = sharedPreferences.getString("mode", null);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    String str2 = (String) nu1;
                    EnumC4483gd1 enumC4483gd2 = EnumC4483gd1.P;
                    if (str2 != null && (string = AbstractC5868ln2.s0(str2).toString()) != null) {
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        for (EnumC4483gd1 enumC4483gd3 : EnumC4483gd1.values()) {
                            if (AbstractC2894ag3.b(enumC4483gd3.O, lowerCase)) {
                                enumC4483gd1 = enumC4483gd3;
                                if (enumC4483gd1 != null) {
                                    enumC4483gd2 = enumC4483gd1;
                                }
                            }
                        }
                        if (enumC4483gd1 != null) {
                            enumC4483gd2 = enumC4483gd1;
                        }
                    }
                    ((InterfaceC0139Bi0) this.b).k(enumC4483gd2);
                    break;
                }
                break;
        }
    }
}
