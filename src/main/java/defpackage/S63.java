package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class S63 {
    public static final Unsafe a;
    public static final Class b;
    public static final P63 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0169 A[PHI: r0
  0x0169: PHI (r0v45 java.lang.reflect.Field) = (r0v37 java.lang.reflect.Field), (r0v39 java.lang.reflect.Field) binds: [B:43:0x0157, B:49:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        P63 j63;
        Field declaredField;
        boolean z;
        boolean z2;
        Field declaredField2;
        Field field;
        P63 p63;
        Unsafe unsafeJ = j();
        a = unsafeJ;
        int i = B23.a;
        b = Memory.class;
        Class cls = Long.TYPE;
        boolean zS = s(cls);
        boolean zS2 = s(Integer.TYPE);
        if (unsafeJ == null) {
            j63 = null;
        } else if (zS) {
            j63 = new M63(unsafeJ);
        } else if (zS2) {
            j63 = new J63(unsafeJ);
        } else {
            j63 = null;
        }
        c = j63;
        if (j63 == null) {
            z = false;
        } else {
            try {
                Class<?> cls2 = ((Unsafe) j63.O).getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                try {
                    declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField == null) {
                    try {
                        declaredField = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField.getType() != Long.TYPE) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(S63.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        d = z;
        P63 p64 = c;
        if (p64 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls3 = ((Unsafe) p64.O).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                Logger.getLogger(S63.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z2 = false;
            }
        }
        e = z2;
        f = u(byte[].class);
        u(boolean[].class);
        a(boolean[].class);
        u(int[].class);
        a(int[].class);
        u(long[].class);
        a(long[].class);
        u(float[].class);
        a(float[].class);
        u(double[].class);
        a(double[].class);
        u(Object[].class);
        a(Object[].class);
        int i2 = B23.a;
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        if (declaredField2 == null) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
                field = null;
            } else {
                field = declaredField2;
            }
        } else {
            field = declaredField2;
        }
        if (field != null && (p63 = c) != null) {
            ((Unsafe) p63.O).objectFieldOffset(field);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Class cls) {
        if (e) {
            ((Unsafe) c.O).arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j, byte b2) {
        P63 p63 = c;
        long j2 = (-4) & j;
        int i = ((Unsafe) p63.O).getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        ((Unsafe) p63.O).putInt(obj, j2, ((255 & b2) << i2) | (i & (~(255 << i2))));
    }

    public static void c(Object obj, long j, byte b2) {
        P63 p63 = c;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        ((Unsafe) p63.O).putInt(obj, j2, ((255 & b2) << i) | (((Unsafe) p63.O).getInt(obj, j2) & (~(255 << i))));
    }

    public static double d(long j, Object obj) {
        return c.v(j, obj);
    }

    public static float e(long j, Object obj) {
        return c.w(j, obj);
    }

    public static int f(long j, Object obj) {
        return ((Unsafe) c.O).getInt(obj, j);
    }

    public static long g(long j, Object obj) {
        return ((Unsafe) c.O).getLong(obj, j);
    }

    public static Object h(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object i(long j, Object obj) {
        return ((Unsafe) c.O).getObject(obj, j);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new G63());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j, boolean z) {
        c.x(obj, j, z);
    }

    public static void l(Object obj, long j, double d2) {
        c.z(obj, j, d2);
    }

    public static void m(Object obj, long j, float f2) {
        c.A(obj, j, f2);
    }

    public static void n(long j, Object obj, int i) {
        ((Unsafe) c.O).putInt(obj, j, i);
    }

    public static void o(Object obj, long j, long j2) {
        ((Unsafe) c.O).putLong(obj, j, j2);
    }

    public static void p(Object obj, long j, Object obj2) {
        ((Unsafe) c.O).putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean q(long j, Object obj) {
        return ((byte) ((((Unsafe) c.O).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean r(long j, Object obj) {
        return ((byte) ((((Unsafe) c.O).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean s(Class cls) {
        int i = B23.a;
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

    public static boolean t(long j, Object obj) {
        return c.B(j, obj);
    }

    public static int u(Class cls) {
        if (e) {
            return ((Unsafe) c.O).arrayBaseOffset(cls);
        }
        return -1;
    }
}
