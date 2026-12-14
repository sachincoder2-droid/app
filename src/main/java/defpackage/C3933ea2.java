package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: renamed from: ea2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3933ea2 {
    public static final C7092qN b;
    public final Context a;

    static {
        C6824pN c6824pNB = C7092qN.b(C3933ea2.class);
        c6824pNB.a(JY.a(C4771hh1.class));
        c6824pNB.a(JY.a(Context.class));
        c6824pNB.f = new C7057qE0(19);
        b = c6824pNB.b();
    }

    public C3933ea2(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
