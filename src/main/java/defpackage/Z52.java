package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Z52 {
    public static final HashSet h;
    public final String[] a;
    public final String[] b;
    public final String[] c;
    public final String[] d;
    public final X52[] e;
    public final int[][] f;
    public final D12 g;

    static {
        List listI = AbstractC6820pM.i("ka", "ki", "ke", "ko", "se", "me", "mein", "main", "mai", "pe", "par", "hai", "hain", "h", "he", "ho", "kaha", "kahan", "kahaan", "kidhar", "kaise", "kese", "kaisa", "kya", "kyu", "kyun", "kaun", "kon", "karu", "karun", "karo", "kar", "karna", "kare", "karte", "do", "de", "dena", "dijiye", "dikhao", "batao", "bata", "chahiye", "khol", "kholo", "kholna", "khulega", "milega", "milta", "mile", "wala", "wali", "wale", "mera", "meri", "mere", "mujhe", "muje", "apna", "apni", "ye", "yeh", "wo", "woh", "aur", "ya", "bhi", "to", "toh", "na", "ab", "abhi", "please", "plz", "pls", "band", "chalu", "badal", "badlo", "badalna", "badalni", "badle", "chahta", "chahti", "chahte", "dekhna", "dekho", "dikha", "lagao", "lagana", "karni", "karne", "kahi", "kidhar", "wahan", "yahan", "kar", "rakho", "rakhna", "the", "a", "an", "of", "in", "on", "off", "for", "where", "is", "are", "how", "my", "i", "can", "change", "set", "open", "find", "show", "turn", "enable", "disable", "setting", "settings", "want", "need", "go", "page", "option", "options", "where's", "wheres", "do", "does", "it", "me", "please", "maya");
        Set set = T12.a;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(T12.b((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        h = AbstractC6552oM.o0(arrayList2);
    }

    public Z52(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, X52[] x52Arr, int[][] iArr, D12 d12) {
        this.a = strArr;
        this.b = strArr2;
        this.c = strArr3;
        this.d = strArr4;
        this.e = x52Arr;
        this.f = iArr;
        this.g = d12;
    }

    public static float a(float[] fArr, X52 x52) {
        float f = 0.0f;
        for (int i : x52.a) {
            float f2 = fArr[i];
            if (f2 > f) {
                f = f2;
            }
        }
        for (int i2 : x52.b) {
            float f3 = fArr[i2];
            if (f3 > f) {
                f = f3;
            }
        }
        return f;
    }

    public final float[] b(String str, String str2, boolean z) {
        String str3 = null;
        if (z) {
            String strH = T12.h(str);
            if (strH.length() >= 3) {
                str3 = strH;
            }
        }
        HashMap map = new HashMap();
        String[] strArr = this.b;
        int length = strArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            String str4 = strArr[i];
            Object objValueOf = map.get(str4);
            if (objValueOf == null) {
                objValueOf = Float.valueOf(AbstractC3439ci3.e(str, strArr[i], str3, this.c[i]));
                map.put(str4, objValueOf);
            }
            float fFloatValue = ((Number) objValueOf).floatValue();
            String str5 = this.d[i];
            if (fFloatValue > 0.0f && str2.length() != 0) {
                if (fFloatValue >= 1.0f && !str2.equals(str5)) {
                    fFloatValue = 0.93f;
                }
                if (fFloatValue < 0.96f && str2.length() >= 3 && str5.length() > str2.length() && AbstractC8011tn2.u(str5, str2, false)) {
                    fFloatValue = 0.96f;
                }
            }
            fArr[i] = fFloatValue;
        }
        return fArr;
    }
}
