package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class UN1 {
    public static final Object[] a = new Object[0];
    public static C6986pz0 b;

    public static String a(AbstractC6065mY0 abstractC6065mY0) {
        if (abstractC6065mY0 instanceof C4995iY0) {
            return ((C4995iY0) abstractC6065mY0).a;
        }
        if (abstractC6065mY0 instanceof C5529kY0) {
            return ((C5529kY0) abstractC6065mY0).a;
        }
        if (abstractC6065mY0 instanceof C5261jY0) {
            return ((C5261jY0) abstractC6065mY0).a;
        }
        if (abstractC6065mY0 instanceof C5797lY0) {
            return ((C5797lY0) abstractC6065mY0).a;
        }
        if (abstractC6065mY0 instanceof C4459gY0) {
            return ((C4459gY0) abstractC6065mY0).a;
        }
        if (AbstractC2894ag3.b(abstractC6065mY0, C4727hY0.a)) {
            return "";
        }
        throw new C6288nN();
    }

    public static NU b(NU nu, OU ou) {
        if (AbstractC2894ag3.b(nu.getKey(), ou)) {
            return nu;
        }
        return null;
    }

    public static PU c(NU nu, OU ou) {
        return AbstractC2894ag3.b(nu.getKey(), ou) ? O50.O : nu;
    }

    public static int d(AbstractC6065mY0 abstractC6065mY0) {
        if (abstractC6065mY0 instanceof C4995iY0) {
            return ((C4995iY0) abstractC6065mY0).c;
        }
        if (abstractC6065mY0 instanceof C5529kY0) {
            return ((C5529kY0) abstractC6065mY0).f;
        }
        return 2;
    }

    public static final Object[] e(Collection collection) {
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static final Object[] f(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Object[] objArrCopyOf = size <= objArr.length ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                if (objArrCopyOf != objArr) {
                    return Arrays.copyOf(objArrCopyOf, i2);
                }
                objArr[i2] = null;
                return objArr;
            }
            i = i2;
        }
    }
}
