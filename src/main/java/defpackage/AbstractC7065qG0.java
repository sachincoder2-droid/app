package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7065qG0 {
    public static final C3639dU a = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C2544Yl2 b;
    public static final ZN1 c;
    public static volatile String d;
    public static volatile C8400vF0 e;
    public static volatile int f;
    public static volatile String g;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
        g = "";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    public static void a(Context context, String str) {
        EnumC8132uF0 enumC8132uF0;
        switch (str) {
            case "BAD_AUTH":
            case "BAD_KEY":
                enumC8132uF0 = EnumC8132uF0.REJECTED;
                break;
            case "BILLING":
                enumC8132uF0 = EnumC8132uF0.BILLING;
                break;
            case "DENIED":
                enumC8132uF0 = EnumC8132uF0.DENIED;
                break;
            default:
                enumC8132uF0 = null;
                break;
        }
        if (enumC8132uF0 == null) {
            return;
        }
        AbstractC5030if3.f(a, null, 0, new C6529oG0(context.getApplicationContext(), enumC8132uF0, null), 3);
    }

    public static void b(String str) {
        d = str;
        C2544Yl2 c2544Yl2 = b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, str);
    }

    public static void c(Context context, int i) {
        AbstractC0094Ax.d(0, context, "maya_key_standing").putString("server_key", AbstractC0707Gu0.c(i)).apply();
    }

    public static int d(Context context) {
        Object nu1;
        boolean z = false;
        int i = 0;
        z = false;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_key_standing", 0);
        String string = sharedPreferences.getString("server_key", null);
        if (string != null) {
            for (int i2 : AbstractC0094Ax.D(4)) {
                if (AbstractC0707Gu0.c(i2).equals(string)) {
                    i = i2;
                    break;
                }
            }
            if (i == 0) {
                return 1;
            }
            return i;
        }
        try {
            ArrayList arrayListF = C2772aE.k.i(context.getApplicationContext()).f();
            if (!arrayListF.isEmpty()) {
                Iterator it = arrayListF.iterator();
                loop1: while (it.hasNext()) {
                    List list = ((C5244jU) it.next()).c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (!((C3040bE) it2.next()).a) {
                                z = true;
                                break loop1;
                            }
                        }
                    }
                }
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Boolean bool = Boolean.FALSE;
        boolean z2 = nu1 instanceof NU1;
        Object obj = nu1;
        if (z2) {
            obj = bool;
        }
        int i3 = ((Boolean) obj).booleanValue() ? 3 : 1;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strC = AbstractC0707Gu0.c(i3);
        editorEdit.putString("server_key", strC).apply();
        C3639dU c3639dU = AbstractC1698Qi0.a;
        AbstractC1698Qi0.b(context, "KEYGATE standing seeded ".concat(strC));
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public static AbstractC9204yF0 e(Context context) {
        Object nu1;
        boolean z;
        try {
            Context applicationContext = context.getApplicationContext();
            S72 s72D = S72.g.d(applicationContext);
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            boolean zA = C8648wA0.a();
            String strQ = s72D.q();
            if (zA) {
                if (AbstractC8011tn2.o(strQ)) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (AbstractC8011tn2.o(s72D.f())) {
                z = false;
            } else {
                z = true;
            }
            String strD = s72D.D("gemini_api_key_hint");
            if (strD == null) {
                strD = "";
            }
            nu1 = Cg3.b(z, !AbstractC8011tn2.o(strD), d(applicationContext), zA, !zA && s72D.t(), e, Cg3.j(strQ), System.currentTimeMillis());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = C8936xF0.a;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return (AbstractC9204yF0) nu1;
    }
}
