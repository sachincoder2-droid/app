package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: s53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7554s53 {
    public static final C7554s53 c = new C7554s53();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final C6666om0 a = new C6666om0(3);

    public final T53 a(Class cls) {
        Charset charset = AbstractC5674l43.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        T53 t53V = (T53) concurrentHashMap.get(cls);
        if (t53V == null) {
            C6666om0 c6666om0 = this.a;
            c6666om0.getClass();
            C7191qj1 c7191qj1 = Y53.a;
            W33.class.isAssignableFrom(cls);
            C8626w53 c8626w53Q = ((RF0) c6666om0.P).q(cls);
            if ((c8626w53Q.d & 2) == 2) {
                C7191qj1 c7191qj2 = Y53.a;
                C0675Gm0 c0675Gm0 = AbstractC9420z33.a;
                t53V = new C5411k53(c7191qj2, c8626w53Q.a);
            } else {
                int i = AbstractC6483o53.a;
                int i2 = F43.a;
                C7191qj1 c7191qj3 = Y53.a;
                C0675Gm0 c0675Gm1 = c8626w53Q.b() + (-1) != 1 ? AbstractC9420z33.a : null;
                int i3 = S43.a;
                t53V = C4609h53.v(c8626w53Q, c7191qj3, c0675Gm1);
            }
            T53 t53 = (T53) concurrentHashMap.putIfAbsent(cls, t53V);
            if (t53 != null) {
                return t53;
            }
        }
        return t53V;
    }
}
