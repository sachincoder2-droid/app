package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7282r5 {
    public static final C9126xy1 a = T03.h(null, H53.Y);
    public static volatile boolean b;

    public static EnumC2025Tm a(Context context) {
        if (!b) {
            b = true;
            EnumC2025Tm enumC2025Tm = null;
            String strF = AbstractC0094Ax.f(context, "maya_agent_avatar", 0, "avatar", null);
            for (EnumC2025Tm enumC2025Tm2 : EnumC2025Tm.values()) {
                if (AbstractC2894ag3.b(enumC2025Tm2.name(), strF)) {
                    enumC2025Tm = enumC2025Tm2;
                    break;
                }
            }
            a.setValue(enumC2025Tm);
        }
        return (EnumC2025Tm) a.getValue();
    }

    public static void b(Context context, EnumC2025Tm enumC2025Tm) {
        a.setValue(enumC2025Tm);
        b = true;
        AbstractC0094Ax.d(0, context, "maya_agent_avatar").putString("avatar", enumC2025Tm != null ? enumC2025Tm.name() : null).apply();
    }
}
