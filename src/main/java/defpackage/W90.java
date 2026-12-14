package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class W90 {
    public static final int j = V90.R.d() - 1;
    public long c;
    public int e;
    public int g;
    public float h;
    public boolean i;
    public V90 a = V90.O;
    public final ArrayList b = new ArrayList();
    public long d = -4611686018427387904L;
    public float f = Float.NaN;

    public W90(long j2) {
        this.c = j2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    public final T90 a(ArrayList arrayList, int i, int i2, long j2) {
        int i3;
        if (this.a == V90.P) {
            return new R90(8);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((N90) obj).a >= 0.9f) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            i3 = 1;
        } else if (arrayList2.size() > 1) {
            i3 = 2;
        } else {
            N90 n90 = (N90) arrayList2.get(0);
            float fMin = Math.min(i, i2);
            float f = n90.d;
            if (f < 0.22f * fMin) {
                i3 = 3;
            } else if (f > fMin * 0.9f) {
                i3 = 4;
            } else {
                float f2 = (f / 2.0f) + n90.b;
                float f3 = (n90.e / 2.0f) + n90.c;
                float f4 = i;
                if (f2 < f4 * 0.2f || f2 > f4 * 0.8f) {
                    i3 = 5;
                } else {
                    float f5 = i2;
                    if (f3 < 0.15f * f5 || f3 > f5 * 0.85f) {
                        i3 = 5;
                    } else {
                        i3 = 0;
                    }
                }
            }
        }
        float fH = 0.0f;
        if (i3 != 0) {
            this.g = 0;
            this.i = false;
            this.h = 0.0f;
            return new R90(i3);
        }
        this.i = true;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            N90 n91 = (N90) it.next();
            if (n91.a >= 0.9f) {
                if (j2 - this.d < 700) {
                    return new R90(8);
                }
                U90 u90C = AbstractC9172y73.c(n91);
                int iOrdinal = this.a.ordinal();
                float f6 = u90C.a;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        fH = AbstractC9316yf3.h(Math.abs(f6) / 0.2f, 0.0f, 1.0f);
                    } else if (iOrdinal != 2) {
                        float f7 = u90C.b;
                        if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                if (iOrdinal != 5) {
                                    throw new C6288nN();
                                }
                            } else if (Float.isNaN(this.f)) {
                                fH = 1.0f;
                            } else {
                                fH = AbstractC9316yf3.h((f7 - this.f) / 0.07f, 0.0f, 1.0f);
                            }
                        } else if (Float.isNaN(this.f)) {
                            fH = 1.0f;
                        } else {
                            fH = AbstractC9316yf3.h((this.f - f7) / 0.07f, 0.0f, 1.0f);
                        }
                    } else {
                        fH = AbstractC9316yf3.h(((-this.e) * f6) / 0.2f, 0.0f, 1.0f);
                    }
                } else if (Math.abs(f6) < 0.12f) {
                    fH = 1.0f;
                } else {
                    fH = AbstractC9316yf3.h(0.12f / Math.abs(f6), 0.0f, 0.99f);
                }
                this.h = fH;
                boolean z = j2 - this.c >= 7000;
                boolean z2 = fH >= 1.0f;
                int i4 = (z2 || z) ? this.g + 1 : 0;
                this.g = i4;
                if (i4 < 2) {
                    return new R90((z2 || z) ? 7 : 6);
                }
                this.g = 0;
                return new S90(n91, u90C);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void b(float[] fArr, U90 u90, long j2) {
        if (this.a == V90.P) {
            return;
        }
        this.b.add(fArr);
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            this.f = u90.b;
        } else if (iOrdinal == 1) {
            this.e = u90.a >= 0.0f ? 1 : -1;
        }
        this.a = (V90) V90.R.get(this.a.ordinal() + 1);
        this.c = j2;
        this.d = j2;
        this.h = 0.0f;
    }
}
