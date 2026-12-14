package defpackage;

import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class CQ0 {
    public static final CQ0 a = new CQ0();

    public final void a(EditorInfo editorInfo, C9516zQ0 c9516zQ0) {
        C9516zQ0 c9516zQ1 = C9516zQ0.Q;
        if (AbstractC2894ag3.b(c9516zQ0, C9516zQ0.Q)) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c9516zQ0, 10));
        Iterator<E> it = c9516zQ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9248yQ0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
