package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: uQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8176uQ0 {
    public static final GM1 a;

    static {
        Object nu1;
        try {
            Method method = InterfaceC6289nN0.class.getClassLoader().loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof GM1) {
                        nu1 = (GM1) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof OY)) {
                    i++;
                }
                nu1 = null;
                break;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        GM1 c7204qm2 = (GM1) (nu1 instanceof NU1 ? null : nu1);
        if (c7204qm2 == null) {
            c7204qm2 = new C7204qm2(C4643hD0.h0);
        }
        a = c7204qm2;
    }
}
