package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Dg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0339Dg0 {
    public static final C4020eu0 a = new C4020eu0(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final C0629Ga2 d;

    static {
        QT1 qt1 = new QT1();
        qt1.a = "fonts-androidx";
        qt1.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ModuleDescriptor.MODULE_VERSION, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), qt1);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new C0629Ga2(0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static C0235Cg0 a(String str, Context context, C8890x5 c8890x5, int i) {
        C4020eu0 c4020eu0 = a;
        Typeface typeface = (Typeface) c4020eu0.a(str);
        if (typeface != null) {
            return new C0235Cg0(typeface);
        }
        try {
            C5062in c5062inB = Y03.b(context, c8890x5);
            int i2 = 1;
            C2002Tg0[] c2002Tg0Arr = (C2002Tg0[]) c5062inB.b;
            int i3 = c5062inB.a;
            if (i3 != 0) {
                if (i3 != 1) {
                    i2 = -3;
                    break;
                }
                i2 = -2;
            } else if (c2002Tg0Arr != null && c2002Tg0Arr.length != 0) {
                i2 = 0;
                for (C2002Tg0 c2002Tg0 : c2002Tg0Arr) {
                    int i4 = c2002Tg0.e;
                    if (i4 != 0) {
                        if (i4 >= 0) {
                            i2 = i4;
                            break;
                        }
                        i2 = -3;
                        break;
                    }
                }
            }
            if (i2 != 0) {
                return new C0235Cg0(i2);
            }
            Typeface typefaceG = AbstractC3051bG2.a.g(context, c2002Tg0Arr, i);
            if (typefaceG == null) {
                return new C0235Cg0(-3);
            }
            c4020eu0.c(str, typefaceG);
            return new C0235Cg0(typefaceG);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0235Cg0(-1);
        }
    }
}
