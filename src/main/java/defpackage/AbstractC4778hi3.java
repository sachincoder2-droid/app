package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: hi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4778hi3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static String a(String str, EnumC3628dR0 enumC3628dR0) {
        if (enumC3628dR0 == EnumC3628dR0.REFUSED_UI) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("appLockToolRefusedUi", new C5911ly1("tool", str));
            return strC == null ? "App locked hai: iske liye pehle app unlock karna hoga, kuch nahi hua." : strC;
        }
        Set set = AbstractC4163fR0.a;
        if (str.equals("find_contact") || str.equals("find_email_address")) {
            C3302cC2 c3302cC3 = C3302cC2.a;
            String strC2 = C3302cC2.c("appLockContactRefused", new C5911ly1("tool", str));
            if (strC2 != null) {
                return strC2;
            }
        } else {
            C3302cC2 c3302cC4 = C3302cC2.a;
            String strC3 = C3302cC2.c("appLockToolRefused", new C5911ly1("tool", str));
            if (strC3 != null) {
                return strC3;
            }
        }
        return "App locked hai: ye private hai, kuch nahi padha ya kiya gaya.";
    }
}
