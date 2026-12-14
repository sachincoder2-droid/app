package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: ys0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9369ys0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;
    public Object h;

    public C9369ys0(int i) {
        this.a = 1;
        this.f = new C8128uE0();
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.c = i;
        this.g = new HashMap(0, 0.75f);
        this.h = new LinkedHashSet();
    }

    public int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = ((C2454Xp0[]) this.h).length;
            while (true) {
                length--;
                i2 = this.c;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = ((C2454Xp0[]) this.h)[length].c;
                i -= i4;
                this.e -= i4;
                this.d--;
                i3++;
            }
            C2454Xp0[] c2454Xp0Arr = (C2454Xp0[]) this.h;
            System.arraycopy(c2454Xp0Arr, i2 + 1, c2454Xp0Arr, i2 + 1 + i3, this.d);
            this.c += i3;
        }
        return i3;
    }

    public Object b(Object obj) {
        synchronized (((C8128uE0) this.f)) {
            Object obj2 = ((HashMap) this.g).get(obj);
            if (obj2 == null) {
                this.e++;
                return null;
            }
            ((LinkedHashSet) this.h).remove(obj);
            ((LinkedHashSet) this.h).add(obj);
            this.d++;
            return obj2;
        }
    }

    public C1849Ru c(int i) throws IOException {
        if (i >= 0) {
            C2454Xp0[] c2454Xp0Arr = AbstractC0075As0.a;
            if (i <= c2454Xp0Arr.length - 1) {
                return c2454Xp0Arr[i].a;
            }
        }
        int length = this.c + 1 + (i - AbstractC0075As0.a.length);
        if (length >= 0) {
            C2454Xp0[] c2454Xp0Arr2 = (C2454Xp0[]) this.h;
            if (length < c2454Xp0Arr2.length) {
                return c2454Xp0Arr2[length].a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public void d(C2454Xp0 c2454Xp0) {
        ((ArrayList) this.f).add(c2454Xp0);
        int i = this.b;
        int i2 = c2454Xp0.c;
        if (i2 > i) {
            AbstractC0450Ei.y((C2454Xp0[]) this.h, null);
            this.c = ((C2454Xp0[]) this.h).length - 1;
            this.d = 0;
            this.e = 0;
            return;
        }
        a((this.e + i2) - i);
        int i3 = this.d + 1;
        C2454Xp0[] c2454Xp0Arr = (C2454Xp0[]) this.h;
        if (i3 > c2454Xp0Arr.length) {
            C2454Xp0[] c2454Xp0Arr2 = new C2454Xp0[c2454Xp0Arr.length * 2];
            System.arraycopy(c2454Xp0Arr, 0, c2454Xp0Arr2, c2454Xp0Arr.length, c2454Xp0Arr.length);
            this.c = ((C2454Xp0[]) this.h).length - 1;
            this.h = c2454Xp0Arr2;
        }
        int i4 = this.c;
        this.c = i4 - 1;
        ((C2454Xp0[]) this.h)[i4] = c2454Xp0;
        this.d++;
        this.e += i2;
    }

    public Object e(Object obj, Object obj2) {
        Object objPut;
        Object objH;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((C8128uE0) this.f)) {
            try {
                this.b = i() + 1;
                objPut = ((HashMap) this.g).put(obj, obj2);
                if (objPut != null) {
                    this.b = i() - 1;
                }
                if (((LinkedHashSet) this.h).contains(obj)) {
                    ((LinkedHashSet) this.h).remove(obj);
                }
                ((LinkedHashSet) this.h).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i = this.c;
        while (true) {
            synchronized (((C8128uE0) this.f)) {
                try {
                    if (i() >= 0 && (!((HashMap) this.g).isEmpty() || i() == 0)) {
                        if (((HashMap) this.g).isEmpty() != ((LinkedHashSet) this.h).isEmpty()) {
                            break;
                        }
                        if (i() <= i || ((HashMap) this.g).isEmpty()) {
                            objH = null;
                            obj3 = null;
                        } else {
                            objH = AbstractC6552oM.H((LinkedHashSet) this.h);
                            obj3 = ((HashMap) this.g).get(objH);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            ZF2.c((HashMap) this.g).remove(objH);
                            ZF2.a((LinkedHashSet) this.h).remove(objH);
                            this.b = i() - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objH == null && obj3 == null) {
                return objPut;
            }
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public C1849Ru f() {
        int i;
        C3349cO1 c3349cO1 = (C3349cO1) this.g;
        byte b = c3349cO1.readByte();
        byte[] bArr = AbstractC5471kJ2.a;
        int i2 = b & 255;
        int i3 = 0;
        boolean z = (b & 128) == 128;
        long jG = g(i2, 127);
        if (!z) {
            return c3349cO1.o(jG);
        }
        C0702Gt c0702Gt = new C0702Gt();
        C2305We c2305We = AbstractC4556gu0.c;
        C2305We c2305We2 = c2305We;
        int i4 = 0;
        for (long j = 0; j < jG; j++) {
            byte b2 = c3349cO1.readByte();
            byte[] bArr2 = AbstractC5471kJ2.a;
            i3 = (i3 << 8) | (b2 & 255);
            i4 += 8;
            while (i4 >= 8) {
                c2305We2 = ((C2305We[]) c2305We2.Q)[(i3 >>> (i4 - 8)) & 255];
                if (((C2305We[]) c2305We2.Q) == null) {
                    c0702Gt.f0(c2305We2.O);
                    i4 -= c2305We2.P;
                    c2305We2 = c2305We;
                } else {
                    i4 -= 8;
                }
            }
        }
        while (i4 > 0) {
            C2305We c2305We3 = ((C2305We[]) c2305We2.Q)[(i3 << (8 - i4)) & 255];
            if (((C2305We[]) c2305We3.Q) != null || (i = c2305We3.P) > i4) {
                break;
            }
            c0702Gt.f0(c2305We3.O);
            i4 -= i;
            c2305We2 = c2305We;
        }
        return c0702Gt.o(c0702Gt.P);
    }

    public int g(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = ((C3349cO1) this.g).readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }

    public Object h(Object obj) {
        Object objRemove;
        synchronized (((C8128uE0) this.f)) {
            objRemove = ((HashMap) this.g).remove(obj);
            ((LinkedHashSet) this.h).remove(obj);
            if (objRemove != null) {
                this.b = i() - 1;
            }
        }
        return objRemove;
    }

    public int i() {
        int i;
        synchronized (((C8128uE0) this.f)) {
            i = this.b;
        }
        return i;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((C8128uE0) this.f)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.c + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C9369ys0(C2674Zs0 c2674Zs0) {
        this.a = 0;
        this.b = 4096;
        this.f = new ArrayList();
        this.g = new C3349cO1(c2674Zs0);
        this.h = new C2454Xp0[8];
        this.c = 7;
    }
}
