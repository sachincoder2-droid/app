package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5303jh {
    public static final C8289uq0 b = new C8289uq0();
    public static volatile C5303jh c;
    public final SharedPreferences a;

    public C5303jh(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final EnumC0627Ga0 a() {
        String string = this.a.getString("relock", null);
        if (string == null) {
            return AbstractC5036ih.d;
        }
        EnumC0627Ga0.Q.getClass();
        return C7191qj1.q(string);
    }

    public final EnumC0338Dg b() {
        C0675Gm0 c0675Gm0 = EnumC0338Dg.P;
        Object obj = null;
        String string = this.a.getString("voice_mode", null);
        c0675Gm0.getClass();
        for (Object obj2 : EnumC0338Dg.U) {
            if (AbstractC2894ag3.b(((EnumC0338Dg) obj2).O, string)) {
                obj = obj2;
                break;
            }
        }
        EnumC0338Dg enumC0338Dg = (EnumC0338Dg) obj;
        return enumC0338Dg == null ? EnumC0338Dg.HELP_NOT_PRIVATE : enumC0338Dg;
    }
}
