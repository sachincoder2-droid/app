package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: tp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8018tp1 {
    public static final Set a = B52.i("invalid_grant", "invalid_client", "unauthorized_client", "invalid_token");

    public static String a(Map map) {
        return AbstractC6552oM.Q(map.entrySet(), "&", null, null, C0880Il1.g0, 30);
    }

    public static String b(C7750sp1 c7750sp1, String str) {
        boolean zO = AbstractC8011tn2.o(str);
        String str2 = c7750sp1.h;
        return zO ? str2 : NK.g(str2, "/", str);
    }
}
