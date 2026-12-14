package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class YH2 {
    public static final Unsafe a;
    public static final Class b;
    public static final XH2 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    static {
        Unsafe unsafeM = m();
        a = unsafeM;
        b = J9.a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        XH2 wh2 = null;
        if (unsafeM != null) {
            if (!J9.a()) {
                wh2 = new WH2(unsafeM);
            } else if (zF) {
                wh2 = new VH2(unsafeM, 1);
            } else if (zF2) {
                wh2 = new VH2(unsafeM, 0);
            }
        }
        c = wh2;
        d = wh2 == null ? false : wh2.s();
        e = wh2 == null ? false : wh2.r();
        f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        if (fieldE != null && wh2 != null) {
            wh2.j(fieldE);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(YH2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int c(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (e) {
            c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (J9.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean f(Class cls) {
        if (!J9.a()) {
            return false;
        }
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j) {
        return c.d(bArr, f + j);
    }

    public static byte h(Object obj, long j) {
        return (byte) ((c.g(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte i(Object obj, long j) {
        return (byte) ((c.g(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static int j(Object obj, long j) {
        return c.g(obj, j);
    }

    public static long k(Object obj, long j) {
        return c.h(obj, j);
    }

    public static Object l(Object obj, long j) {
        return c.i(obj, j);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new UH2());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(byte[] bArr, long j, byte b2) {
        c.l(bArr, f + j, b2);
    }

    public static void o(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iG = c.g(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        q(obj, j2, ((255 & b2) << i) | (iG & (~(255 << i))));
    }

    public static void p(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        q(obj, j2, ((255 & b2) << i) | (c.g(obj, j2) & (~(255 << i))));
    }

    public static void q(Object obj, long j, int i) {
        c.o(obj, j, i);
    }

    public static void r(Object obj, long j, long j2) {
        c.p(obj, j, j2);
    }

    public static void s(Object obj, long j, Object obj2) {
        c.q(obj, j, obj2);
    }
}
