package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Jk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0979Jk0 extends AbstractC4580h0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0979Jk0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected VG2 unknownFields;

    public AbstractC0979Jk0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = VG2.f;
    }

    public static AbstractC0979Jk0 g(Class cls) {
        AbstractC0979Jk0 abstractC0979Jk0 = defaultInstanceMap.get(cls);
        if (abstractC0979Jk0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0979Jk0 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC0979Jk0 == null) {
            abstractC0979Jk0 = (AbstractC0979Jk0) ((AbstractC0979Jk0) YH2.b(cls)).f(6);
            if (abstractC0979Jk0 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0979Jk0);
        }
        return abstractC0979Jk0;
    }

    public static Object h(Method method, Object obj, Object... objArr) {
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

    public static final boolean i(AbstractC0979Jk0 abstractC0979Jk0, boolean z) {
        byte bByteValue = ((Byte) abstractC0979Jk0.f(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        AM1 am1 = AM1.c;
        am1.getClass();
        boolean zIsInitialized = am1.a(abstractC0979Jk0.getClass()).isInitialized(abstractC0979Jk0);
        if (z) {
            abstractC0979Jk0.f(2);
        }
        return zIsInitialized;
    }

    public static void m(Class cls, AbstractC0979Jk0 abstractC0979Jk0) {
        abstractC0979Jk0.k();
        defaultInstanceMap.put(cls, abstractC0979Jk0);
    }

    @Override // defpackage.AbstractC4580h0
    public final int a() {
        return b(null);
    }

    @Override // defpackage.AbstractC4580h0
    public final int b(GZ1 gz1) {
        int serializedSize;
        int serializedSize2;
        if (j()) {
            if (gz1 == null) {
                AM1 am1 = AM1.c;
                am1.getClass();
                serializedSize2 = am1.a(getClass()).getSerializedSize(this);
            } else {
                serializedSize2 = gz1.getSerializedSize(this);
            }
            if (serializedSize2 >= 0) {
                return serializedSize2;
            }
            throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", serializedSize2));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Reader.READ_DONE) != Integer.MAX_VALUE) {
            return i & Reader.READ_DONE;
        }
        if (gz1 == null) {
            AM1 am2 = AM1.c;
            am2.getClass();
            serializedSize = am2.a(getClass()).getSerializedSize(this);
        } else {
            serializedSize = gz1.getSerializedSize(this);
        }
        n(serializedSize);
        return serializedSize;
    }

    @Override // defpackage.AbstractC4580h0
    public final void c(C5748lM c5748lM) {
        AM1 am1 = AM1.c;
        am1.getClass();
        GZ1 gz1A = am1.a(getClass());
        C6666om0 c6666om0 = c5748lM.a;
        if (c6666om0 == null) {
            c6666om0 = new C6666om0(c5748lM);
        }
        gz1A.b(this, c6666om0);
    }

    public final void d() {
        this.memoizedHashCode = 0;
    }

    public final void e() {
        n(Reader.READ_DONE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AM1 am1 = AM1.c;
        am1.getClass();
        return am1.a(getClass()).equals(this, (AbstractC0979Jk0) obj);
    }

    public abstract Object f(int i);

    public final int hashCode() {
        if (j()) {
            AM1 am1 = AM1.c;
            am1.getClass();
            return am1.a(getClass()).hashCode(this);
        }
        if (this.memoizedHashCode == 0) {
            AM1 am2 = AM1.c;
            am2.getClass();
            this.memoizedHashCode = am2.a(getClass()).hashCode(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        this.memoizedSerializedSize &= Reader.READ_DONE;
    }

    public final AbstractC0979Jk0 l() {
        return (AbstractC0979Jk0) f(4);
    }

    public final void n(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC6494o8.j("serialized size must be non-negative, was ", i));
        }
        this.memoizedSerializedSize = (i & Reader.READ_DONE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC0856If1.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC0856If1.c(this, sb, 0);
        return sb.toString();
    }
}
