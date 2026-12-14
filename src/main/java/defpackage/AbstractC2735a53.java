package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: a53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2735a53 {
    public static final C1487Oh1 a = new C1487Oh1();

    public static Set a(Context context) {
        String strF = AbstractC0094Ax.f(context, "maya_message_alerts", 0, "announce_apps", null);
        if (strF == null) {
            return AbstractC2885af.b;
        }
        List listD0 = AbstractC5868ln2.d0(strF, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList2);
    }

    public static String b(C0461Ek2 c0461Ek2, String str, float f, double d, boolean z, boolean z2, Boolean bool) {
        String str2;
        Locale locale = Locale.US;
        String str3 = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(c0461Ek2.a)}, 1));
        String str4 = c0461Ek2.b ? "accept" : "reject";
        String strZ = AbstractC5868ln2.Z(str, "_maya");
        String str5 = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String str6 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        String str7 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c0461Ek2.d)}, 1));
        String str8 = z2 ? " retry=1" : "";
        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
            str2 = "1";
        } else if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
            str2 = "0";
        } else {
            if (bool != null) {
                throw new C6288nN();
            }
            str2 = "-";
        }
        StringBuilder sbN = AbstractC0094Ax.n("WAKE stage2 score=", str3, " dec=", str4, " model=");
        AbstractC0707Gu0.p(sbN, strZ, " peak=", str5, " ms=");
        AbstractC0707Gu0.p(sbN, str6, " thr=", str7, " block=");
        sbN.append(z ? 1 : 0);
        sbN.append(str8);
        sbN.append(" media=");
        sbN.append(str2);
        return sbN.toString();
    }

    public static float c(float[] fArr) {
        if (fArr.length != 4) {
            return Float.NaN;
        }
        float f = fArr[0];
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            return Float.NaN;
        }
        return AbstractC9316yf3.h(1.0f - f, 0.0f, 1.0f);
    }
}
