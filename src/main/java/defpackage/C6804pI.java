package defpackage;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: pI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6804pI {
    public Method a;
    public Method b;
    public Method c;

    public /* synthetic */ C6804pI(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
