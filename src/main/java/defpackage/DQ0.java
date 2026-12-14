package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class DQ0 {
    public static final DQ0 a = new DQ0();

    public final Object a(C9516zQ0 c9516zQ0) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c9516zQ0, 10));
        Iterator<E> it = c9516zQ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9248yQ0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(C8761wc c8761wc, C9516zQ0 c9516zQ0) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c9516zQ0, 10));
        Iterator<E> it = c9516zQ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9248yQ0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c8761wc.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
