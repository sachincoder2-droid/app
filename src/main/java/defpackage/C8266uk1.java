package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: uk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8266uk1 implements RandomAccess {
    public Object[] O;
    public C7462rk1 P;
    public int Q = 0;

    public C8266uk1(Object[] objArr) {
        this.O = objArr;
    }

    public final void a(int i, Object obj) {
        j(this.Q + 1);
        Object[] objArr = this.O;
        int i2 = this.Q;
        if (i != i2) {
            AbstractC0450Ei.n(objArr, objArr, i + 1, i, i2);
        }
        objArr[i] = obj;
        this.Q++;
    }

    public final void c(Object obj) {
        j(this.Q + 1);
        Object[] objArr = this.O;
        int i = this.Q;
        objArr[i] = obj;
        this.Q = i + 1;
    }

    public final void d(int i, C8266uk1 c8266uk1) {
        if (c8266uk1.l()) {
            return;
        }
        j(this.Q + c8266uk1.Q);
        Object[] objArr = this.O;
        int i2 = this.Q;
        if (i != i2) {
            AbstractC0450Ei.n(objArr, objArr, c8266uk1.Q + i, i, i2);
        }
        AbstractC0450Ei.n(c8266uk1.O, objArr, i, 0, c8266uk1.Q);
        this.Q += c8266uk1.Q;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        j(list.size() + this.Q);
        Object[] objArr = this.O;
        if (i != this.Q) {
            AbstractC0450Ei.n(objArr, objArr, list.size() + i, i, this.Q);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = list.get(i2);
        }
        this.Q = list.size() + this.Q;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + this.Q);
        Object[] objArr = this.O;
        if (i != this.Q) {
            AbstractC0450Ei.n(objArr, objArr, collection.size() + i, i, this.Q);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i3;
        }
        this.Q = collection.size() + this.Q;
        return true;
    }

    public final List g() {
        C7462rk1 c7462rk1 = this.P;
        if (c7462rk1 != null) {
            return c7462rk1;
        }
        C7462rk1 c7462rk2 = new C7462rk1(this);
        this.P = c7462rk2;
        return c7462rk2;
    }

    public final void h() {
        Object[] objArr = this.O;
        int i = this.Q;
        while (true) {
            i--;
            if (-1 >= i) {
                this.Q = 0;
                return;
            }
            objArr[i] = null;
        }
    }

    public final boolean i(Object obj) {
        int i = this.Q - 1;
        if (i >= 0) {
            for (int i2 = 0; !AbstractC2894ag3.b(this.O[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void j(int i) {
        Object[] objArr = this.O;
        if (objArr.length < i) {
            this.O = Arrays.copyOf(objArr, Math.max(i, objArr.length * 2));
        }
    }

    public final int k(Object obj) {
        int i = this.Q;
        if (i <= 0) {
            return -1;
        }
        Object[] objArr = this.O;
        int i2 = 0;
        while (!AbstractC2894ag3.b(obj, objArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final boolean l() {
        return this.Q == 0;
    }

    public final boolean m() {
        return this.Q != 0;
    }

    public final boolean n(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return false;
        }
        o(iK);
        return true;
    }

    public final Object o(int i) {
        Object[] objArr = this.O;
        Object obj = objArr[i];
        int i2 = this.Q;
        if (i != i2 - 1) {
            AbstractC0450Ei.n(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this.Q - 1;
        this.Q = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void p(int i, int i2) {
        if (i2 > i) {
            int i3 = this.Q;
            if (i2 < i3) {
                Object[] objArr = this.O;
                AbstractC0450Ei.n(objArr, objArr, i, i2, i3);
            }
            int i4 = this.Q;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.O[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.Q = i5;
        }
    }
}
