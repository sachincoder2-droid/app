package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: cU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3372cU0 {
    public static final LQ1 a = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final LQ1 b = new LQ1("[^\\p{L}\\p{N}]+");

    public static Set a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayListC0 = AbstractC6552oM.c0(b.h(0, lowerCase), a.h(0, lowerCase));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            if (((String) obj).length() > 2) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }
}
