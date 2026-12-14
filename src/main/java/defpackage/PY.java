package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PY extends AbstractC5061im2 {
    public static final Object h = new Object();
    public int c;
    public int d;
    public C2431Xj1 e = AbstractC9090xp1.a;
    public Object f = h;
    public int g;

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        PY py = (PY) abstractC5061im2;
        this.e = py.e;
        this.f = py.f;
        this.g = py.g;
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new PY();
    }

    public final boolean c(RY ry, AbstractC0133Bg2 abstractC0133Bg2) {
        boolean z;
        boolean z2;
        Object obj = AbstractC0757Hg2.b;
        synchronized (obj) {
            z = true;
            z2 = (this.c == abstractC0133Bg2.d() && this.d == abstractC0133Bg2.h()) ? false : true;
        }
        if (this.f == h || (z2 && this.g != d(ry, abstractC0133Bg2))) {
            z = false;
        }
        if (z && z2) {
            synchronized (obj) {
                this.c = abstractC0133Bg2.d();
                this.d = abstractC0133Bg2.h();
            }
        }
        return z;
    }

    public final int d(RY ry, AbstractC0133Bg2 abstractC0133Bg2) throws Throwable {
        C2431Xj1 c2431Xj1;
        int i;
        int i2;
        int i3;
        int i4;
        AbstractC5061im2 abstractC5061im2J;
        synchronized (AbstractC0757Hg2.b) {
            c2431Xj1 = this.e;
        }
        char c = 7;
        if (c2431Xj1.e == 0) {
            return 7;
        }
        C8266uk1 c8266uk1C = T03.c();
        int i5 = c8266uk1C.Q;
        int i6 = 1;
        if (i5 > 0) {
            Object[] objArr = c8266uk1C.O;
            int i7 = 0;
            do {
                ((C7371rQ) objArr[i7]).b();
                i7++;
            } while (i7 < i5);
        }
        try {
            Object[] objArr2 = c2431Xj1.b;
            int[] iArr = c2431Xj1.c;
            long[] jArr = c2431Xj1.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i8 = 0;
                while (true) {
                    long j = jArr[i8];
                    if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j & 255) < 128) {
                                int i12 = (i8 << 3) + i11;
                                InterfaceC4258fm2 interfaceC4258fm2 = (InterfaceC4258fm2) objArr2[i12];
                                if (iArr[i12] == i6) {
                                    if (interfaceC4258fm2 instanceof RY) {
                                        RY ry2 = (RY) interfaceC4258fm2;
                                        i = 0;
                                        try {
                                            abstractC5061im2J = ry2.h((PY) AbstractC0757Hg2.j(ry2.R, abstractC0133Bg2), abstractC0133Bg2, false, ry2.P);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i13 = c8266uk1C.Q;
                                            if (i13 > 0) {
                                                Object[] objArr3 = c8266uk1C.O;
                                                int i14 = i;
                                                do {
                                                    ((C7371rQ) objArr3[i14]).a();
                                                    i14++;
                                                } while (i14 < i13);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        abstractC5061im2J = AbstractC0757Hg2.j(interfaceC4258fm2.d(), abstractC0133Bg2);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(abstractC5061im2J)) * 31) + abstractC5061im2J.a;
                                }
                                i4 = 8;
                            } else {
                                i4 = i9;
                            }
                            j >>= i4;
                            i11++;
                            i9 = i4;
                            i6 = 1;
                        }
                        i2 = 0;
                        if (i10 != i9) {
                            break;
                        }
                    } else {
                        i2 = 0;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                    c = 7;
                    i6 = 1;
                }
                i3 = iIdentityHashCode;
            } else {
                i2 = 0;
                i3 = 7;
            }
            int i15 = c8266uk1C.Q;
            if (i15 <= 0) {
                return i3;
            }
            Object[] objArr4 = c8266uk1C.O;
            int i16 = i2;
            do {
                ((C7371rQ) objArr4[i16]).a();
                i16++;
            } while (i16 < i15);
            return i3;
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
    }
}
