package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class YN0 extends AbstractMap implements Serializable {
    public static final C6793pF0 V = new C6793pF0(7);
    public final Comparator O;
    public XN0 P;
    public int Q;
    public int R;
    public final XN0 S;
    public WN0 T;
    public WN0 U;

    public YN0() {
        C6793pF0 c6793pF0 = V;
        this.Q = 0;
        this.R = 0;
        this.S = new XN0();
        this.O = c6793pF0;
    }

    public final XN0 a(Object obj, boolean z) {
        int iCompareTo;
        XN0 xn0;
        XN0 xn1 = this.P;
        C6793pF0 c6793pF0 = V;
        Comparator comparator = this.O;
        if (xn1 != null) {
            Comparable comparable = comparator == c6793pF0 ? (Comparable) obj : null;
            while (true) {
                Object obj2 = xn1.T;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return xn1;
                }
                XN0 xn2 = iCompareTo < 0 ? xn1.P : xn1.Q;
                if (xn2 == null) {
                    break;
                }
                xn1 = xn2;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        XN0 xn3 = this.S;
        if (xn1 != null) {
            xn0 = new XN0(xn1, obj, xn3, xn3.S);
            if (iCompareTo < 0) {
                xn1.P = xn0;
            } else {
                xn1.Q = xn0;
            }
            b(xn1, true);
        } else {
            if (comparator == c6793pF0 && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            xn0 = new XN0(xn1, obj, xn3, xn3.S);
            this.P = xn0;
        }
        this.Q++;
        this.R++;
        return xn0;
    }

    public final void b(XN0 xn0, boolean z) {
        while (xn0 != null) {
            XN0 xn1 = xn0.P;
            XN0 xn2 = xn0.Q;
            int i = xn1 != null ? xn1.V : 0;
            int i2 = xn2 != null ? xn2.V : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                XN0 xn3 = xn2.P;
                XN0 xn4 = xn2.Q;
                int i4 = (xn3 != null ? xn3.V : 0) - (xn4 != null ? xn4.V : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(xn0);
                } else {
                    f(xn2);
                    e(xn0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                XN0 xn5 = xn1.P;
                XN0 xn6 = xn1.Q;
                int i5 = (xn5 != null ? xn5.V : 0) - (xn6 != null ? xn6.V : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(xn0);
                } else {
                    e(xn1);
                    f(xn0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                xn0.V = i + 1;
                if (z) {
                    return;
                }
            } else {
                xn0.V = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            xn0 = xn0.O;
        }
    }

    public final void c(XN0 xn0, boolean z) {
        XN0 xn1;
        XN0 xn2;
        int i;
        if (z) {
            XN0 xn3 = xn0.S;
            xn3.R = xn0.R;
            xn0.R.S = xn3;
        }
        XN0 xn4 = xn0.P;
        XN0 xn5 = xn0.Q;
        XN0 xn6 = xn0.O;
        int i2 = 0;
        if (xn4 == null || xn5 == null) {
            if (xn4 != null) {
                d(xn0, xn4);
                xn0.P = null;
            } else if (xn5 != null) {
                d(xn0, xn5);
                xn0.Q = null;
            } else {
                d(xn0, null);
            }
            b(xn6, false);
            this.Q--;
            this.R++;
            return;
        }
        if (xn4.V > xn5.V) {
            XN0 xn7 = xn4.Q;
            while (true) {
                XN0 xn8 = xn7;
                xn2 = xn4;
                xn4 = xn8;
                if (xn4 == null) {
                    break;
                } else {
                    xn7 = xn4.Q;
                }
            }
        } else {
            XN0 xn9 = xn5.P;
            while (true) {
                xn1 = xn5;
                xn5 = xn9;
                if (xn5 == null) {
                    break;
                } else {
                    xn9 = xn5.P;
                }
            }
            xn2 = xn1;
        }
        c(xn2, false);
        XN0 xn10 = xn0.P;
        if (xn10 != null) {
            i = xn10.V;
            xn2.P = xn10;
            xn10.O = xn2;
            xn0.P = null;
        } else {
            i = 0;
        }
        XN0 xn11 = xn0.Q;
        if (xn11 != null) {
            i2 = xn11.V;
            xn2.Q = xn11;
            xn11.O = xn2;
            xn0.Q = null;
        }
        xn2.V = Math.max(i, i2) + 1;
        d(xn0, xn2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.P = null;
        this.Q = 0;
        this.R++;
        XN0 xn0 = this.S;
        xn0.S = xn0;
        xn0.R = xn0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        XN0 xn0A = null;
        if (obj != null) {
            try {
                xn0A = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return xn0A != null;
    }

    public final void d(XN0 xn0, XN0 xn1) {
        XN0 xn2 = xn0.O;
        xn0.O = null;
        if (xn1 != null) {
            xn1.O = xn2;
        }
        if (xn2 == null) {
            this.P = xn1;
        } else if (xn2.P == xn0) {
            xn2.P = xn1;
        } else {
            xn2.Q = xn1;
        }
    }

    public final void e(XN0 xn0) {
        XN0 xn1 = xn0.P;
        XN0 xn2 = xn0.Q;
        XN0 xn3 = xn2.P;
        XN0 xn4 = xn2.Q;
        xn0.Q = xn3;
        if (xn3 != null) {
            xn3.O = xn0;
        }
        d(xn0, xn2);
        xn2.P = xn0;
        xn0.O = xn2;
        int iMax = Math.max(xn1 != null ? xn1.V : 0, xn3 != null ? xn3.V : 0) + 1;
        xn0.V = iMax;
        xn2.V = Math.max(iMax, xn4 != null ? xn4.V : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        WN0 wn0 = this.T;
        if (wn0 != null) {
            return wn0;
        }
        WN0 wn1 = new WN0(this, 0);
        this.T = wn1;
        return wn1;
    }

    public final void f(XN0 xn0) {
        XN0 xn1 = xn0.P;
        XN0 xn2 = xn0.Q;
        XN0 xn3 = xn1.P;
        XN0 xn4 = xn1.Q;
        xn0.P = xn4;
        if (xn4 != null) {
            xn4.O = xn0;
        }
        d(xn0, xn1);
        xn1.Q = xn0;
        xn0.O = xn1;
        int iMax = Math.max(xn2 != null ? xn2.V : 0, xn4 != null ? xn4.V : 0) + 1;
        xn0.V = iMax;
        xn1.V = Math.max(iMax, xn3 != null ? xn3.V : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        XN0 xn0A;
        if (obj != null) {
            try {
                xn0A = a(obj, false);
            } catch (ClassCastException unused) {
                xn0A = null;
            }
        } else {
            xn0A = null;
        }
        if (xn0A != null) {
            return xn0A.U;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        WN0 wn0 = this.U;
        if (wn0 != null) {
            return wn0;
        }
        WN0 wn1 = new WN0(this, 1);
        this.U = wn1;
        return wn1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        XN0 xn0A = a(obj, true);
        Object obj3 = xn0A.U;
        xn0A.U = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        XN0 xn0A;
        if (obj != null) {
            try {
                xn0A = a(obj, false);
            } catch (ClassCastException unused) {
                xn0A = null;
            }
        } else {
            xn0A = null;
        }
        if (xn0A != null) {
            c(xn0A, true);
        }
        if (xn0A != null) {
            return xn0A.U;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Q;
    }
}
