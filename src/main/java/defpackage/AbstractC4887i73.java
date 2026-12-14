package defpackage;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: i73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4887i73 {
    public static final int[] a = {-13749194, -43691, -11470213, -918900, -9658113, -34362, -7607811, -1644826, -9735552, -37266, -9830508, -91, -6503681, -27937, -5963777, -1};

    public static void a(Throwable th, Throwable th2) {
        if (th != th2) {
            Integer num = MD0.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC3313cF1.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static int b(int i) {
        return a[AbstractC9316yf3.i(i, 0, 15)];
    }

    public static C4810hq2 c(long j, long j2, long j3, long j4, long j5, long j6, C7639sQ c7639sQ, int i) {
        long jD;
        if ((i & 1) != 0) {
            float f = AbstractC1005Jq2.a;
            jD = BM.d(10, c7639sQ);
        } else {
            jD = j;
        }
        long j7 = (i & 4) != 0 ? C8427vM.g : j3;
        float f2 = AbstractC1005Jq2.a;
        long jD2 = BM.d(11, c7639sQ);
        long jD3 = (i & 16) != 0 ? BM.d(24, c7639sQ) : j4;
        long jD4 = (i & 32) != 0 ? BM.d(39, c7639sQ) : j5;
        long jD5 = (i & 64) != 0 ? BM.d(24, c7639sQ) : j6;
        long jD6 = BM.d(39, c7639sQ);
        long jB = C8427vM.b(1.0f, BM.d(35, c7639sQ));
        C7204qm2 c7204qm2 = BM.a;
        return new C4810hq2(jD, j2, j7, jD2, jD3, jD4, jD5, jD6, Qh3.g(jB, ((AM) c7639sQ.l(c7204qm2)).p), Qh3.g(C8427vM.b(0.12f, BM.d(18, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p), C8427vM.g, Qh3.g(C8427vM.b(0.38f, BM.d(18, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p), Qh3.g(C8427vM.b(0.38f, BM.d(18, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p), Qh3.g(C8427vM.b(0.12f, BM.d(39, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p), Qh3.g(C8427vM.b(0.12f, BM.d(18, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p), Qh3.g(C8427vM.b(0.38f, BM.d(39, c7639sQ)), ((AM) c7639sQ.l(c7204qm2)).p));
    }

    public static String d(Class cls) {
        LinkedHashMap linkedHashMap = C8542vm1.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            InterfaceC7738sm1 interfaceC7738sm1 = (InterfaceC7738sm1) cls.getAnnotation(InterfaceC7738sm1.class);
            strValue = interfaceC7738sm1 != null ? interfaceC7738sm1.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, strValue);
        }
        return strValue;
    }

    public static int e(int i, int i2, int i3) {
        return (AbstractC9316yf3.i(i, 0, 255) << 16) | (-16777216) | (AbstractC9316yf3.i(i2, 0, 255) << 8) | AbstractC9316yf3.i(i3, 0, 255);
    }
}
