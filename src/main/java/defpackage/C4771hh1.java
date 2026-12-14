package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;

/* JADX INFO: renamed from: hh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4771hh1 {
    public static final Object b = new Object();
    public static C4771hh1 c;
    public IN a;

    public static C4771hh1 c() {
        C4771hh1 c4771hh1;
        synchronized (b) {
            Je3.j("MlKitContext has not been initialized", c != null);
            c4771hh1 = c;
            Je3.h(c4771hh1);
        }
        return c4771hh1;
    }

    public static C4771hh1 d(Context context, ExecutorC1418Nq0 executorC1418Nq0) {
        C4771hh1 c4771hh1;
        synchronized (b) {
            Je3.j("MlKitContext is already initialized", c == null);
            C4771hh1 c4771hh2 = new C4771hh1();
            c = c4771hh2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList arrayListW = new NY(6, context, new LS1(MlKitComponentDiscoveryService.class)).w();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C5407k5 c5407k5 = FN.f;
            arrayList.addAll(arrayListW);
            arrayList2.add(C7092qN.c(context, Context.class, new Class[0]));
            arrayList2.add(C7092qN.c(c4771hh2, C4771hh1.class, new Class[0]));
            IN in = new IN(executorC1418Nq0, arrayList, arrayList2, c5407k5);
            c4771hh2.a = in;
            in.j(true);
            c4771hh1 = c;
        }
        return c4771hh1;
    }

    public final Object a(Class cls) {
        Je3.j("MlKitContext has been deleted", c == this);
        Je3.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
