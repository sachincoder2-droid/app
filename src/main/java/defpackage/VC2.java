package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class VC2 {
    public static WeakReference b;
    public C8890x5 a;

    public final synchronized UC2 a() {
        String str;
        UC2 uc2;
        C8890x5 c8890x5 = this.a;
        synchronized (((ArrayDeque) c8890x5.e)) {
            str = (String) ((ArrayDeque) c8890x5.e).peek();
        }
        Pattern pattern = UC2.d;
        uc2 = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                uc2 = new UC2(strArrSplit[0], strArrSplit[1]);
            }
        }
        return uc2;
    }
}
