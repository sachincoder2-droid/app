package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.KeyEvent;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: tF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7864tF0 {
    public static final C7191qj1 a = new C7191qj1(19);
    public static final H53 b = new H53(19);

    public static final void a(List list, boolean z, InterfaceC3170bi1 interfaceC3170bi1, Double d, Integer num, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(2131595938);
        if (list.size() < 2) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new QU0(list, z, interfaceC3170bi1, d, num, interfaceC0139Bi0, i, 0);
                return;
            }
            return;
        }
        long jI = i(z);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        long jB = C8427vM.b(0.55f, C4506gi.c().j);
        c4506gi.a();
        AbstractC6106mg3.a(AbstractC2456Xp2.a(interfaceC3170bi1, Integer.valueOf(list.size()), new SU0(interfaceC0139Bi0, list, null)), new TU0(list, d, C8427vM.b(0.5f, C4506gi.c().q), jI, num, jB), c7639sQ, 0);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new QU0(list, z, interfaceC3170bi1, d, num, interfaceC0139Bi0, i, 1);
        }
    }

    public static final void b(ArrayList arrayList, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1853809341);
        if (arrayList.size() < 2) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new UU0(arrayList, z, interfaceC3170bi1, i, 0);
                return;
            }
            return;
        }
        AbstractC6106mg3.a(interfaceC3170bi1, new C3252c20(arrayList, i(z), 5), c7639sQ, (i >> 6) & 14);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new UU0(arrayList, z, interfaceC3170bi1, i, 1);
        }
    }

    public static final int c(float f, int i, int i2) {
        if (i2 <= 1 || i <= 0) {
            return 0;
        }
        int i3 = i2 - 1;
        return AbstractC9316yf3.i((int) (AbstractC9316yf3.h(f / i, 0.0f, 1.0f) * i3), 0, i3);
    }

    public static String d(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        int iL;
        char cCharAt;
        StringBuilder sb = new StringBuilder(str.length() + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        int i = 0;
        while (i < str.length() && (iL = AbstractC5868ln2.L(str, "<<", i, false, 4)) >= 0) {
            int i2 = iL + 2;
            int i3 = i2;
            while (i3 < str.length() && (('a' <= (cCharAt = str.charAt(i3)) && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_')))) {
                i3++;
            }
            if (i3 == i2 || !str.startsWith(">>", i3)) {
                sb.append((CharSequence) str, i, i2);
                i = i2;
            } else {
                sb.append((CharSequence) str, i, iL);
                String strSubstring = (String) interfaceC0139Bi0.k(str.substring(i2, i3));
                if (strSubstring == null) {
                    strSubstring = str.substring(iL, i3 + 2);
                }
                sb.append(strSubstring);
                i = i3 + 2;
            }
        }
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static Context e(Context context) {
        String strB;
        Context applicationContext = context.getApplicationContext();
        return (Build.VERSION.SDK_INT < 30 || (strB = AbstractC3906eU.b(context)) == null) ? applicationContext : AbstractC3906eU.a(applicationContext, strB);
    }

    public static Application f(Context context) {
        String strB;
        Context contextE = e(context);
        while (contextE instanceof ContextWrapper) {
            if (contextE instanceof Application) {
                return (Application) contextE;
            }
            ContextWrapper contextWrapper = (ContextWrapper) contextE;
            Context baseContext = contextWrapper.getBaseContext();
            contextE = (Build.VERSION.SDK_INT < 30 || (strB = AbstractC3906eU.b(contextWrapper)) == null) ? baseContext : AbstractC3906eU.a(baseContext, strB);
        }
        return null;
    }

    public static final long g(KeyEvent keyEvent) {
        return Fg3.a(keyEvent.getKeyCode());
    }

    public static final int h(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final long i(boolean z) {
        if (z) {
            C4506gi.a.a();
            return C4506gi.c().n;
        }
        C4506gi.a.a();
        return C4506gi.c().o;
    }
}
