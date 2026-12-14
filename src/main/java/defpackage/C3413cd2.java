package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: renamed from: cd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3413cd2 extends AbstractC5650l0 implements InterfaceC1246Lz0 {
    public static final C3413cd2 P = new C3413cd2(new Object[0]);
    public final Object[] O;

    public C3413cd2(Object[] objArr) {
        this.O = objArr;
        int length = objArr.length;
    }

    @Override // defpackage.J
    public final int d() {
        return this.O.length;
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 e(int i, Object obj) {
        Object[] objArr = this.O;
        Hh3.b(i, objArr.length);
        if (i == objArr.length) {
            return f(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC0450Ei.q(objArr, objArr2, 0, i, 6);
            AbstractC0450Ei.n(objArr, objArr2, i + 1, i, objArr.length);
            objArr2[i] = obj;
            return new C3413cd2(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC0450Ei.n(objArr, objArrCopyOf, i + 1, i, objArr.length - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new OB1(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 f(Object obj) {
        Object[] objArr = this.O;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new C3413cd2(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new OB1(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Hh3.a(i, d());
        return this.O[i];
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 h(Collection collection) {
        Object[] objArr = this.O;
        if (collection.size() + objArr.length > 32) {
            PB1 pb1I = i();
            pb1I.addAll(collection);
            return pb1I.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new C3413cd2(objArrCopyOf);
    }

    @Override // defpackage.AbstractC5650l0
    public final PB1 i() {
        return new PB1(this, null, this.O, 0);
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC0450Ei.C(this.O, obj);
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 j(C5382k0 c5382k0) {
        Object[] objArr = this.O;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) c5382k0.k(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        if (length == 0) {
            return P;
        }
        AbstractC5813lb3.d(length, objArrCopyOf.length);
        return new C3413cd2(Arrays.copyOfRange(objArrCopyOf, 0, length));
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 k(int i) {
        Object[] objArr = this.O;
        Hh3.a(i, objArr.length);
        if (objArr.length == 1) {
            return P;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        AbstractC0450Ei.n(objArr, objArrCopyOf, i, i + 1, objArr.length);
        return new C3413cd2(objArrCopyOf);
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 l(int i, Object obj) {
        Hh3.a(i, d());
        Object[] objArr = this.O;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new C3413cd2(objArrCopyOf);
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.O;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i2 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i2 < 0) {
                    return -1;
                }
                length2 = i2;
            }
        }
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final ListIterator listIterator(int i) {
        Hh3.b(i, d());
        return new C1014Jt(this.O, i, d());
    }
}
