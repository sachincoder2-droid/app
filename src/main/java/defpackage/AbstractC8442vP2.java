package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: renamed from: vP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC8442vP2 {
    public static final boolean a(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "none";
        }
        if (i == 2) {
            return "no_mic_type";
        }
        if (i == 3) {
            return "silenced";
        }
        throw null;
    }

    public static int c(int i, int i2, int i3) {
        return C3528d33.c(i) + i2 + i3;
    }

    public static C8494vc0 d(int i, NY ny) {
        ny.M(new C9425z43(i));
        return ny.u();
    }

    public static AccessibilityNodeInfo e(ET2 et2, String str, MayaAccessibilityService mayaAccessibilityService) {
        return mayaAccessibilityService.q(et2.k().concat(str));
    }

    public static HashMap f(Class cls, BZ2 bz2) {
        HashMap map = new HashMap();
        map.put(cls, bz2);
        return map;
    }

    public static HashMap g(Class cls, C9425z43 c9425z43) {
        HashMap map = new HashMap();
        map.put(cls, c9425z43);
        return map;
    }

    public static BZ2 h(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new BZ2(i);
    }

    public static C9425z43 i(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new C9425z43(i);
    }

    public static void j(StringBuilder sb, boolean z) {
        sb.append(z);
        AbstractC3806e6.c(sb.toString());
    }

    public static void k(HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
    }

    public static /* synthetic */ void l(InterfaceC5138j43 interfaceC5138j43) {
        if (interfaceC5138j43 != null) {
            throw new ClassCastException();
        }
    }
}
