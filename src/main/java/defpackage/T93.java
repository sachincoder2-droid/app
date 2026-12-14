package defpackage;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class T93 {
    public static String a(String str) {
        Set set = AbstractC8535vk2.a;
        ArrayList arrayListD = AbstractC8535vk2.d(str.toLowerCase(Locale.ROOT));
        LinkedHashSet linkedHashSetG = B52.g(AbstractC8535vk2.a, AbstractC8535vk2.c);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (!linkedHashSetG.contains(AbstractC8535vk2.a((String) obj))) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList.isEmpty() ? arrayListD : arrayList, " ", null, null, null, 62);
    }

    public static Q93 b(String str, List list) {
        Object next;
        String strA = a(str);
        int length = strA.length();
        C4507gi0 c4507gi0 = C4507gi0.a;
        if (length == 0 || list.isEmpty()) {
            return c4507gi0;
        }
        String strH = AbstractC5297jf3.h(str);
        if (strH != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C3971ei0) next).a, strH));
            C3971ei0 c3971ei0 = (C3971ei0) next;
            if (c3971ei0 != null) {
                return new C4775hi0(c3971ei0);
            }
        }
        for (InterfaceC0139Bi0 interfaceC0139Bi0 : AbstractC6820pM.i(new R8(strA, 8), new R8(strA, 9), new R8(strA, 10), new R8(strA, 11), new R8(strA, 12))) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C3971ei0 c3971ei1 = (C3971ei0) obj;
                if ((!AbstractC8011tn2.o(c3971ei1.b)) && ((Boolean) interfaceC0139Bi0.k(c3971ei1)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1) {
                return new C4775hi0((C3971ei0) arrayList.get(0));
            }
            if (arrayList.size() > 1) {
                return new C4239fi0(arrayList);
            }
        }
        return c4507gi0;
    }

    public static final BlendMode c(int i) {
        if (We3.h(i, 0)) {
            return BlendMode.CLEAR;
        }
        if (We3.h(i, 1)) {
            return BlendMode.SRC;
        }
        if (We3.h(i, 2)) {
            return BlendMode.DST;
        }
        if (We3.h(i, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (We3.h(i, 4)) {
            return BlendMode.DST_OVER;
        }
        if (We3.h(i, 5)) {
            return BlendMode.SRC_IN;
        }
        if (We3.h(i, 6)) {
            return BlendMode.DST_IN;
        }
        if (We3.h(i, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (We3.h(i, 8)) {
            return BlendMode.DST_OUT;
        }
        if (We3.h(i, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (We3.h(i, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (We3.h(i, 11)) {
            return BlendMode.XOR;
        }
        if (We3.h(i, 12)) {
            return BlendMode.PLUS;
        }
        if (We3.h(i, 13)) {
            return BlendMode.MODULATE;
        }
        if (We3.h(i, 14)) {
            return BlendMode.SCREEN;
        }
        if (We3.h(i, 15)) {
            return BlendMode.OVERLAY;
        }
        if (We3.h(i, 16)) {
            return BlendMode.DARKEN;
        }
        if (We3.h(i, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (We3.h(i, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (We3.h(i, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (We3.h(i, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (We3.h(i, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (We3.h(i, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (We3.h(i, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (We3.h(i, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (We3.h(i, 25)) {
            return BlendMode.HUE;
        }
        if (We3.h(i, 26)) {
            return BlendMode.SATURATION;
        }
        if (We3.h(i, 27)) {
            return BlendMode.COLOR;
        }
        return We3.h(i, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode d(int i) {
        if (We3.h(i, 0)) {
            return PorterDuff.Mode.CLEAR;
        }
        if (We3.h(i, 1)) {
            return PorterDuff.Mode.SRC;
        }
        if (We3.h(i, 2)) {
            return PorterDuff.Mode.DST;
        }
        if (We3.h(i, 3)) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (We3.h(i, 4)) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (We3.h(i, 5)) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (We3.h(i, 6)) {
            return PorterDuff.Mode.DST_IN;
        }
        if (We3.h(i, 7)) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (We3.h(i, 8)) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (We3.h(i, 9)) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (We3.h(i, 10)) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (We3.h(i, 11)) {
            return PorterDuff.Mode.XOR;
        }
        if (We3.h(i, 12)) {
            return PorterDuff.Mode.ADD;
        }
        if (We3.h(i, 14)) {
            return PorterDuff.Mode.SCREEN;
        }
        if (We3.h(i, 15)) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (We3.h(i, 16)) {
            return PorterDuff.Mode.DARKEN;
        }
        if (We3.h(i, 17)) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return We3.h(i, 13) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static final int e(int i, int i2) {
        return (i & 16777215) | (AbstractC9316yf3.i(i2, 0, 255) << 24);
    }
}
