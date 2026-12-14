package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Eq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0485Eq2 {
    public static final List a = AbstractC6820pM.i("google", "motorola", "nothing", "hmd", "nokia", "fairphone", "sony", "lava", "micromax");
    public static final Set b = B52.i(R82.MOBILE_DATA, R82.HOTSPOT, R82.AIRPLANE, R82.DARK_MODE);
    public static final List c = AbstractC6820pM.i("wlan", "ap", "swlan", "softap", "wifi", "wl");
    public static final List d = AbstractC6820pM.i("rndis", "usb", "ncm", "bt", "bnep", "eth");

    public static C0381Dq2 a(String str) {
        return new C0381Dq2(2, 12, str, null, null);
    }
}
