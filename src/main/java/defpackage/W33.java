package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class W33 extends AbstractC7539s23 {
    private static final Map zzb = new ConcurrentHashMap();
    protected B63 zzc;
    private int zzd;

    public W33() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = B63.f;
    }

    public static W33 e(Class cls) {
        Map map = zzb;
        W33 w33 = (W33) map.get(cls);
        if (w33 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                w33 = (W33) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (w33 == null) {
            w33 = (W33) ((W33) S63.h(cls)).m(6, null);
            if (w33 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, w33);
        }
        return w33;
    }

    public static Object f(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void h(Class cls, W33 w33) {
        w33.g();
        zzb.put(cls, w33);
    }

    public static final boolean j(W33 w33, boolean z) {
        byte bByteValue = ((Byte) w33.m(1, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zH = C7554s53.c.a(w33.getClass()).h(w33);
        if (z) {
            w33.m(2, true == zH ? w33 : null);
        }
        return zH;
    }

    @Override // defpackage.InterfaceC3003b53
    public final boolean a() {
        return j(this, true);
    }

    @Override // defpackage.AbstractC7539s23
    public final int b(T53 t53) {
        if (k()) {
            int iB = t53.b(this);
            if (iB >= 0) {
                return iB;
            }
            throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", iB));
        }
        int i = this.zzd & Reader.READ_DONE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iB2 = t53.b(this);
        if (iB2 < 0) {
            throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", iB2));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iB2;
        return iB2;
    }

    public final int c() {
        int iB;
        if (k()) {
            iB = C7554s53.c.a(getClass()).b(this);
            if (iB < 0) {
                throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", iB));
            }
        } else {
            iB = this.zzd & Reader.READ_DONE;
            if (iB == Integer.MAX_VALUE) {
                iB = C7554s53.c.a(getClass()).b(this);
                if (iB < 0) {
                    throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", iB));
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iB;
            }
        }
        return iB;
    }

    public final M33 d() {
        return (M33) m(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C7554s53.c.a(getClass()).g(this, (W33) obj);
    }

    public final void g() {
        this.zzd &= Reader.READ_DONE;
    }

    public final int hashCode() {
        if (k()) {
            return C7554s53.c.a(getClass()).i(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int i2 = C7554s53.c.a(getClass()).i(this);
        this.zza = i2;
        return i2;
    }

    public final void i() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Reader.READ_DONE;
    }

    public final boolean k() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final void l(C3528d33 c3528d33) {
        T53 t53A = C7554s53.c.a(getClass());
        RF0 rf0 = c3528d33.a;
        if (rf0 == null) {
            rf0 = new RF0(c3528d33);
        }
        t53A.c(this, rf0);
    }

    public abstract Object m(int i, W33 w33);

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC3805e53.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC3805e53.c(this, sb, 0);
        return sb.toString();
    }
}
