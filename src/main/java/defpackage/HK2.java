package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class HK2 {
    public final C0242Ci a;
    public final C0242Ci b;
    public final C0242Ci c;

    public HK2(C0242Ci c0242Ci, C0242Ci c0242Ci2, C0242Ci c0242Ci3) {
        this.a = c0242Ci;
        this.b = c0242Ci2;
        this.c = c0242Ci3;
    }

    public abstract IK2 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0242Ci c0242Ci = this.c;
        Class cls2 = (Class) c0242Ci.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(AbstractC7055qD2.k(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        c0242Ci.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        C0242Ci c0242Ci = this.a;
        Method method = (Method) c0242Ci.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, HK2.class.getClassLoader()).getDeclaredMethod("read", HK2.class);
        c0242Ci.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0242Ci c0242Ci = this.b;
        Method method = (Method) c0242Ci.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, HK2.class);
        c0242Ci.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((IK2) this).e.readParcelable(IK2.class.getClassLoader());
    }

    public final JK2 g() {
        String string = ((IK2) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (JK2) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(JK2 jk2) {
        if (jk2 == null) {
            ((IK2) this).e.writeString(null);
            return;
        }
        try {
            ((IK2) this).e.writeString(b(jk2.getClass()).getName());
            IK2 ik2A = a();
            try {
                d(jk2.getClass()).invoke(null, jk2, ik2A);
                int i = ik2A.i;
                if (i >= 0) {
                    int i2 = ik2A.d.get(i);
                    Parcel parcel = ik2A.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(jk2.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
