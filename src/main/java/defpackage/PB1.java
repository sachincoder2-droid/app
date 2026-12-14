package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class PB1 extends AbstractC4848i0 implements Collection, UE0 {
    public AbstractC5650l0 O;
    public Object[] P;
    public Object[] Q;
    public int R;
    public UF0 S = new UF0(4);
    public Object[] T;
    public Object[] U;
    public int V;

    public PB1(AbstractC5650l0 abstractC5650l0, Object[] objArr, Object[] objArr2, int i) {
        this.O = abstractC5650l0;
        this.P = objArr;
        this.Q = objArr2;
        this.R = i;
        this.T = objArr;
        this.U = objArr2;
        this.V = abstractC5650l0.size();
    }

    public static void h(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final int A(InterfaceC0139Bi0 interfaceC0139Bi0, Object[] objArr, int i, C3514d1 c3514d1) {
        Object[] objArrO = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) interfaceC0139Bi0.k(obj)).booleanValue()) {
                if (!z) {
                    objArrO = o(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrO[i2] = obj;
                i2++;
            }
        }
        c3514d1.a = objArrO;
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    public final boolean B(InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i;
        int iH = H();
        Object[] objArrS = null;
        C3514d1 c3514d1 = new C3514d1(null);
        boolean z = false;
        if (this.T == null) {
            int iA = A(interfaceC0139Bi0, this.U, iH, c3514d1);
            if (iA == iH) {
                iA = iH;
            } else {
                Object[] objArr = (Object[]) c3514d1.a;
                Arrays.fill(objArr, iA, iH, (Object) null);
                this.U = objArr;
                this.V -= iH - iA;
            }
            if (iA != iH) {
                z = true;
            }
        } else {
            AbstractC4044f0 abstractC4044f0N = n(0);
            int i2 = 32;
            int iA2 = 32;
            while (iA2 == 32 && abstractC4044f0N.hasNext()) {
                iA2 = A(interfaceC0139Bi0, (Object[]) abstractC4044f0N.next(), 32, c3514d1);
            }
            if (iA2 == 32) {
                int iA3 = A(interfaceC0139Bi0, this.U, iH, c3514d1);
                if (iA3 == iH) {
                    iA3 = iH;
                } else {
                    Object[] objArr2 = (Object[]) c3514d1.a;
                    Arrays.fill(objArr2, iA3, iH, (Object) null);
                    this.U = objArr2;
                    this.V -= iH - iA3;
                }
                if (iA3 == 0) {
                    u(this.T, this.V, this.R);
                }
                if (iA3 != iH) {
                    z = true;
                }
            } else {
                int i3 = (abstractC4044f0N.O - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iZ = iA2;
                while (abstractC4044f0N.hasNext()) {
                    iZ = z(interfaceC0139Bi0, (Object[]) abstractC4044f0N.next(), 32, iZ, c3514d1, arrayList2, arrayList);
                    i3 = i3;
                    i2 = i2;
                }
                int i4 = i3;
                int iZ2 = z(interfaceC0139Bi0, this.U, iH, iZ, c3514d1, arrayList2, arrayList);
                Object[] objArr3 = (Object[]) c3514d1.a;
                Arrays.fill(objArr3, iZ2, i2, (Object) null);
                Object[] objArrV = arrayList.isEmpty() ? this.T : v(this.T, i4, this.R, arrayList.iterator());
                int size = i4 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    Se3.d("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.R = 0;
                } else {
                    int i5 = size - 1;
                    while (true) {
                        i = this.R;
                        if ((i5 >> i) != 0) {
                            break;
                        }
                        this.R = i - 5;
                        objArrV = objArrV[0];
                    }
                    objArrS = s(objArrV, i5, i);
                }
                this.T = objArrS;
                this.U = objArr3;
                this.V = size + iZ2;
                z = true;
            }
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] C(Object[] objArr, int i, int i2, C3514d1 c3514d1) {
        int iF = AbstractC3157bf3.f(i2, i);
        if (i == 0) {
            Object obj = objArr[iF];
            Object[] objArrO = o(objArr);
            int i3 = iF + 1;
            System.arraycopy(objArr, i3, objArrO, iF, 32 - i3);
            objArrO[31] = c3514d1.a;
            c3514d1.a = obj;
            return objArrO;
        }
        int iF2 = objArr[31] == null ? AbstractC3157bf3.f(E() - 1, i) : 31;
        Object[] objArrO2 = o(objArr);
        int i4 = i - 5;
        int i5 = iF + 1;
        if (i5 <= iF2) {
            while (true) {
                objArrO2[iF2] = C((Object[]) objArrO2[iF2], i4, 0, c3514d1);
                if (iF2 == i5) {
                    break;
                }
                iF2--;
            }
        }
        objArrO2[iF] = C((Object[]) objArrO2[iF], i4, i2, c3514d1);
        return objArrO2;
    }

    public final Object D(Object[] objArr, int i, int i2, int i3) {
        int iD = d() - i;
        if (iD == 1) {
            Object obj = this.U[0];
            u(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.U;
        Object obj2 = objArr2[i3];
        Object[] objArrO = o(objArr2);
        int i4 = i3 + 1;
        System.arraycopy(objArr2, i4, objArrO, i3, iD - i4);
        objArrO[iD - 1] = null;
        this.T = objArr;
        this.U = objArrO;
        this.V = (i + iD) - 1;
        this.R = i2;
        return obj2;
    }

    public final int E() {
        int i = this.V;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] F(Object[] objArr, int i, int i2, Object obj, C3514d1 c3514d1) {
        int iF = AbstractC3157bf3.f(i2, i);
        Object[] objArrO = o(objArr);
        if (i != 0) {
            objArrO[iF] = F((Object[]) objArrO[iF], i - 5, i2, obj, c3514d1);
            return objArrO;
        }
        if (objArrO != objArr) {
            ((AbstractList) this).modCount++;
        }
        c3514d1.a = objArrO[iF];
        objArrO[iF] = obj;
        return objArrO;
    }

    public final void G(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrQ;
        if (i3 < 1) {
            Se3.d("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrO = o(objArr);
        objArr2[0] = objArrO;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            AbstractC0450Ei.n(objArrO, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrQ = objArrO;
            } else {
                objArrQ = q();
                i3--;
                objArr2[i3] = objArrQ;
            }
            int i7 = i2 - i6;
            AbstractC0450Ei.n(objArrO, objArr3, 0, i7, i2);
            AbstractC0450Ei.n(objArrO, objArrQ, size + 1, i4, i7);
            objArr3 = objArrQ;
        }
        Iterator it = collection.iterator();
        h(objArrO, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrQ2 = q();
            h(objArrQ2, 0, it);
            objArr2[i8] = objArrQ2;
        }
        h(objArr3, 0, it);
    }

    public final int H() {
        int i = this.V;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        Hh3.b(i, d());
        if (i == d()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        if (i >= iE) {
            l(i - iE, obj, this.T);
        } else {
            C3514d1 c3514d1 = new C3514d1(null);
            l(0, c3514d1.a, k(this.T, this.R, i, obj, c3514d1));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Object[] objArrQ;
        Hh3.b(i, this.V);
        if (i == this.V) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.V - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.U;
            Object[] objArrO = o(objArr);
            System.arraycopy(objArr, i3, objArrO, size2 + 1, H() - i3);
            h(objArrO, i3, collection.iterator());
            this.U = objArrO;
            this.V = collection.size() + this.V;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iH = H();
        int size3 = collection.size() + this.V;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= E()) {
            objArrQ = q();
            G(collection, i, this.U, iH, objArr2, size, objArrQ);
        } else if (size3 > iH) {
            int i4 = size3 - iH;
            objArrQ = p(this.U, i4);
            j(collection, i, i4, objArr2, size, objArrQ);
        } else {
            Object[] objArr3 = this.U;
            objArrQ = q();
            int i5 = iH - size3;
            System.arraycopy(objArr3, i5, objArrQ, 0, iH - i5);
            int i6 = 32 - i5;
            Object[] objArrP = p(this.U, i6);
            int i7 = size - 1;
            objArr2[i7] = objArrP;
            j(collection, i, i6, objArr2, i7, objArrP);
        }
        this.T = w(this.T, i2, objArr2);
        this.U = objArrQ;
        this.V = collection.size() + this.V;
        return true;
    }

    @Override // defpackage.AbstractC4848i0
    public final int d() {
        return this.V;
    }

    @Override // defpackage.AbstractC4848i0
    public final Object e(int i) {
        Hh3.a(i, d());
        ((AbstractList) this).modCount++;
        int iE = E();
        if (i >= iE) {
            return D(this.T, iE, this.R, i - iE);
        }
        C3514d1 c3514d1 = new C3514d1(this.U[0]);
        D(C(this.T, this.R, i, c3514d1), iE, this.R, 0);
        return c3514d1.a;
    }

    public final AbstractC5650l0 f() {
        AbstractC5650l0 ob1;
        Object[] objArr = this.T;
        if (objArr == this.P && this.U == this.Q) {
            ob1 = this.O;
        } else {
            this.S = new UF0(4);
            this.P = objArr;
            Object[] objArr2 = this.U;
            this.Q = objArr2;
            if (objArr == null) {
                ob1 = objArr2.length == 0 ? C3413cd2.P : new C3413cd2(Arrays.copyOf(this.U, d()));
            } else {
                ob1 = new OB1(objArr, objArr2, d(), this.R);
            }
        }
        this.O = ob1;
        return ob1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        Hh3.a(i, d());
        if (E() <= i) {
            objArr = this.U;
        } else {
            objArr = this.T;
            for (int i2 = this.R; i2 > 0; i2 -= 5) {
                objArr = (Object[]) objArr[AbstractC3157bf3.f(i, i2)];
            }
        }
        return objArr[i & 31];
    }

    public final int i() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.T == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i4 = i >> 5;
        AbstractC4044f0 abstractC4044f0N = n(E() >> 5);
        int i5 = i3;
        Object[] objArrP = objArr2;
        while (abstractC4044f0N.O - 1 != i4) {
            Object[] objArr3 = (Object[]) abstractC4044f0N.previous();
            AbstractC0450Ei.n(objArr3, objArrP, 0, 32 - i2, 32);
            objArrP = p(objArr3, i2);
            i5--;
            objArr[i5] = objArrP;
        }
        Object[] objArr4 = (Object[]) abstractC4044f0N.previous();
        int iE = i3 - (((E() >> 5) - 1) - i4);
        if (iE < i3) {
            objArr2 = objArr[iE];
        }
        G(collection, i, objArr4, 32, objArr, iE, objArr2);
    }

    public final Object[] k(Object[] objArr, int i, int i2, Object obj, C3514d1 c3514d1) {
        Object obj2;
        int iF = AbstractC3157bf3.f(i2, i);
        if (i == 0) {
            c3514d1.a = objArr[31];
            Object[] objArrO = o(objArr);
            System.arraycopy(objArr, iF, objArrO, iF + 1, 31 - iF);
            objArrO[iF] = obj;
            return objArrO;
        }
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        objArrO2[iF] = k((Object[]) objArrO2[iF], i3, i2, obj, c3514d1);
        while (true) {
            iF++;
            if (iF >= 32 || (obj2 = objArrO2[iF]) == null) {
                break;
            }
            objArrO2[iF] = k((Object[]) obj2, i3, 0, c3514d1.a, c3514d1);
        }
        return objArrO2;
    }

    public final void l(int i, Object obj, Object[] objArr) {
        int iH = H();
        Object[] objArrO = o(this.U);
        if (iH < 32) {
            AbstractC0450Ei.n(this.U, objArrO, i + 1, i, iH);
            objArrO[i] = obj;
            this.T = objArr;
            this.U = objArrO;
            this.V++;
            return;
        }
        Object[] objArr2 = this.U;
        Object obj2 = objArr2[31];
        AbstractC0450Ei.n(objArr2, objArrO, i + 1, i, 31);
        objArrO[i] = obj;
        x(objArr, objArrO, r(obj2));
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        Hh3.b(i, d());
        return new RB1(this, i);
    }

    public final boolean m(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.S;
    }

    public final AbstractC4044f0 n(int i) {
        Object[] objArr = this.T;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int iE = E() >> 5;
        Hh3.b(i, iE);
        int i2 = this.R;
        return i2 == 0 ? new C1014Jt(objArr, i) : new C6527oF2(objArr, i, iE, i2 / 5);
    }

    public final Object[] o(Object[] objArr) {
        if (objArr == null) {
            return q();
        }
        if (m(objArr)) {
            return objArr;
        }
        Object[] objArrQ = q();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC0450Ei.q(objArr, objArrQ, 0, length, 6);
        return objArrQ;
    }

    public final Object[] p(Object[] objArr, int i) {
        if (m(objArr)) {
            System.arraycopy(objArr, 0, objArr, i, 32 - i);
            return objArr;
        }
        Object[] objArrQ = q();
        System.arraycopy(objArr, 0, objArrQ, i, 32 - i);
        return objArrQ;
    }

    public final Object[] q() {
        Object[] objArr = new Object[33];
        objArr[32] = this.S;
        return objArr;
    }

    public final Object[] r(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.S;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return B(new C5382k0(1, collection));
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (!(i2 >= 0)) {
            Se3.d("shift should be positive");
            throw null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int iF = AbstractC3157bf3.f(i, i2);
        Object objS = s((Object[]) objArr[iF], i, i2 - 5);
        if (iF < 31) {
            int i3 = iF + 1;
            if (objArr[i3] != null) {
                if (m(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrQ = q();
                System.arraycopy(objArr, 0, objArrQ, 0, i3);
                objArr = objArrQ;
            }
        }
        if (objS == objArr[iF]) {
            return objArr;
        }
        Object[] objArrO = o(objArr);
        objArrO[iF] = objS;
        return objArrO;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Hh3.a(i, d());
        if (E() > i) {
            C3514d1 c3514d1 = new C3514d1(null);
            this.T = F(this.T, this.R, i, obj, c3514d1);
            return c3514d1.a;
        }
        Object[] objArrO = o(this.U);
        if (objArrO != this.U) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrO[i2];
        objArrO[i2] = obj;
        this.U = objArrO;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, int i2, C3514d1 c3514d1) {
        Object[] objArrT;
        int iF = AbstractC3157bf3.f(i2 - 1, i);
        if (i == 5) {
            c3514d1.a = objArr[iF];
            objArrT = null;
        } else {
            objArrT = t((Object[]) objArr[iF], i - 5, i2, c3514d1);
        }
        if (objArrT == null && iF == 0) {
            return null;
        }
        Object[] objArrO = o(objArr);
        objArrO[iF] = objArrT;
        return objArrO;
    }

    public final void u(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.T = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.U = objArr;
            this.V = i;
            this.R = i2;
            return;
        }
        C3514d1 c3514d1 = new C3514d1(null);
        Object[] objArrT = t(objArr, i2, i, c3514d1);
        this.U = (Object[]) c3514d1.a;
        this.V = i;
        if (objArrT[1] == null) {
            this.T = (Object[]) objArrT[0];
            this.R = i2 - 5;
        } else {
            this.T = objArrT;
            this.R = i2;
        }
    }

    public final Object[] v(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            Se3.d("invalid buffersIterator");
            throw null;
        }
        if (!(i2 >= 0)) {
            Se3.d("negative shift");
            throw null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrO = o(objArr);
        int iF = AbstractC3157bf3.f(i, i2);
        int i3 = i2 - 5;
        objArrO[iF] = v((Object[]) objArrO[iF], i, i3, it);
        while (true) {
            iF++;
            if (iF >= 32 || !it.hasNext()) {
                break;
            }
            objArrO[iF] = v((Object[]) objArrO[iF], 0, i3, it);
        }
        return objArrO;
    }

    public final Object[] w(Object[] objArr, int i, Object[][] objArr2) {
        C2974b0 c2974b0 = new C2974b0(objArr2, 1);
        int i2 = i >> 5;
        int i3 = this.R;
        Object[] objArrV = i2 < (1 << i3) ? v(objArr, i, i3, c2974b0) : o(objArr);
        while (c2974b0.hasNext()) {
            this.R += 5;
            objArrV = r(objArrV);
            int i4 = this.R;
            v(objArrV, 1 << i4, i4, c2974b0);
        }
        return objArrV;
    }

    public final void x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.V;
        int i2 = i >> 5;
        int i3 = this.R;
        if (i2 > (1 << i3)) {
            this.T = y(r(objArr), objArr2, this.R + 5);
            this.U = objArr3;
            this.R += 5;
            this.V++;
            return;
        }
        if (objArr == null) {
            this.T = objArr2;
            this.U = objArr3;
            this.V = i + 1;
        } else {
            this.T = y(objArr, objArr2, i3);
            this.U = objArr3;
            this.V++;
        }
    }

    public final Object[] y(Object[] objArr, Object[] objArr2, int i) {
        int iF = AbstractC3157bf3.f(d() - 1, i);
        Object[] objArrO = o(objArr);
        if (i == 5) {
            objArrO[iF] = objArr2;
        } else {
            objArrO[iF] = y((Object[]) objArrO[iF], objArr2, i - 5);
        }
        return objArrO;
    }

    public final int z(InterfaceC0139Bi0 interfaceC0139Bi0, Object[] objArr, int i, int i2, C3514d1 c3514d1, ArrayList arrayList, ArrayList arrayList2) {
        if (m(objArr)) {
            arrayList.add(objArr);
        }
        Object[] objArr2 = (Object[]) c3514d1.a;
        Object[] objArrQ = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (!((Boolean) interfaceC0139Bi0.k(obj)).booleanValue()) {
                if (i2 == 32) {
                    objArrQ = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : q();
                    i2 = 0;
                }
                objArrQ[i2] = obj;
                i2++;
            }
        }
        c3514d1.a = objArrQ;
        if (objArr2 != objArrQ) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iH = H();
        if (iH < 32) {
            Object[] objArrO = o(this.U);
            objArrO[iH] = obj;
            this.U = objArrO;
            this.V = d() + 1;
        } else {
            x(this.T, this.U, r(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iH = H();
        Iterator it = collection.iterator();
        if (32 - iH >= collection.size()) {
            Object[] objArrO = o(this.U);
            h(objArrO, iH, it);
            this.U = objArrO;
            this.V = collection.size() + this.V;
        } else {
            int size = ((collection.size() + iH) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrO2 = o(this.U);
            h(objArrO2, iH, it);
            objArr[0] = objArrO2;
            for (int i = 1; i < size; i++) {
                Object[] objArrQ = q();
                h(objArrQ, 0, it);
                objArr[i] = objArrQ;
            }
            this.T = w(this.T, E(), objArr);
            Object[] objArrQ2 = q();
            h(objArrQ2, 0, it);
            this.U = objArrQ2;
            this.V = collection.size() + this.V;
        }
        return true;
    }
}
