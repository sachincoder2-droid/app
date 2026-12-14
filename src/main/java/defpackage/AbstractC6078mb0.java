package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: mb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6078mb0 {
    public static final C3669db0 a;
    public static final C3669db0 b;
    public static final List c;
    public static final long d;
    public static final C2544Yl2 e;
    public static final ZN1 f;
    public static final C3639dU g;
    public static volatile C2020Tk2 h;
    public static final C2544Yl2 i;
    public static final ZN1 j;
    public static volatile C2020Tk2 k;

    static {
        C3669db0 c3669db0 = new C3669db0("yunet_640.tflite", 246892L, "5ed5fc93b91677fd1e796daf6554c313f2ff8d9b3c5321f71a1a1c60d71051f3");
        a = c3669db0;
        C3669db0 c3669db1 = new C3669db0("sface_w8.tflite", 9868712L, "7b1dd90ab90781cc3dc99b68837c09aace20ef281d13f5a2f3c5b7130ee44460");
        b = c3669db1;
        List listI = AbstractC6820pM.i(c3669db0, c3669db1);
        c = listI;
        Iterator it = listI.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((C3669db0) it.next()).b;
        }
        d = j2;
        C4472gb0 c4472gb0 = C4472gb0.a;
        C2544Yl2 c2544Yl2A = U63.a(c4472gb0);
        e = c2544Yl2A;
        f = new ZN1(c2544Yl2A);
        g = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        C2544Yl2 c2544Yl2A2 = U63.a(c4472gb0);
        i = c2544Yl2A2;
        j = new ZN1(c2544Yl2A2);
    }

    public static void a() {
        C2020Tk2 c2020Tk2 = h;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        h = null;
        C2544Yl2 c2544Yl2 = e;
        if (c2544Yl2.getValue() instanceof C3936eb0) {
            C4472gb0 c4472gb0 = C4472gb0.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c4472gb0);
        }
    }

    public static void b() {
        C2020Tk2 c2020Tk2 = k;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        k = null;
        C2544Yl2 c2544Yl2 = i;
        if (c2544Yl2.getValue() instanceof C3936eb0) {
            C4472gb0 c4472gb0 = C4472gb0.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c4472gb0);
        }
    }

    public static void c(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (g(applicationContext)) {
            return;
        }
        C2020Tk2 c2020Tk2 = h;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            h = AbstractC5030if3.f(g, null, 0, new C5542kb0(applicationContext, null), 3);
        }
    }

    public static void d(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (f(applicationContext)) {
            return;
        }
        C2020Tk2 c2020Tk2 = k;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            k = AbstractC5030if3.f(g, null, 0, new C5810lb0(applicationContext, null), 3);
        }
    }

    public static File e(Context context, C3669db0 c3669db0) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "face_models"), c3669db0.a);
    }

    public static boolean f(Context context) {
        boolean z = e(context, a).length() == 246892;
        if (z) {
            C2544Yl2 c2544Yl2 = i;
            if (!(c2544Yl2.getValue() instanceof C4740hb0)) {
                C4740hb0 c4740hb0 = C4740hb0.a;
                c2544Yl2.getClass();
                c2544Yl2.j(null, c4740hb0);
            }
        }
        return z;
    }

    public static boolean g(Context context) {
        List<C3669db0> list = c;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (C3669db0 c3669db0 : list) {
                if (e(context, c3669db0).length() != c3669db0.b) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            C2544Yl2 c2544Yl2 = e;
            if (!(c2544Yl2.getValue() instanceof C4740hb0)) {
                C4740hb0 c4740hb0 = C4740hb0.a;
                c2544Yl2.getClass();
                c2544Yl2.j(null, c4740hb0);
            }
        }
        return z;
    }
}
