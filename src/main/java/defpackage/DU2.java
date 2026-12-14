package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class DU2 {
    public final InterfaceC0035Ai0 a;
    public final InterfaceC0035Ai0 b;
    public long h;
    public final long c = 45000;
    public final long d = 300;
    public final long e = 1200;
    public final ArrayList f = new ArrayList();
    public int g = 1;
    public final C8791wi i = new C8791wi();

    public DU2(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1) {
        this.a = interfaceC0035Ai0;
        this.b = interfaceC0035Ai1;
    }

    public final boolean a(int i, C8998xU2 c8998xU2, boolean z, float f, Float f2) {
        Object objPrevious;
        if (z || c8998xU2.b == null || Float.isNaN(f)) {
            return false;
        }
        ArrayList arrayList = this.f;
        C8998xU2 c8998xU3 = (C8998xU2) AbstractC6552oM.L(i - 1, arrayList);
        if (c8998xU3 == null || c8998xU3.g == 1) {
            return false;
        }
        List listSubList = arrayList.subList(0, i);
        ListIterator listIterator = listSubList.listIterator(listSubList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((C8998xU2) objPrevious).g != 2);
        C8998xU2 c8998xU4 = (C8998xU2) objPrevious;
        if (c8998xU4 == null || c8998xU2.c - c8998xU3.d > ((Number) this.b.a()).longValue()) {
            return false;
        }
        float f3 = c8998xU4.i;
        Float fValueOf = Float.isNaN(f3) ? null : Float.valueOf(f3);
        if (fValueOf == null && f2 == null) {
            return false;
        }
        if (fValueOf == null || f >= fValueOf.floatValue() - 14.0f) {
            return f2 == null || f >= f2.floatValue() - 14.0f;
        }
        return false;
    }

    public final synchronized void b(int i) {
        try {
            Iterator it = this.f.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((C8998xU2) it.next()).a == i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 >= 0) {
                long j = this.h;
                byte[] bArr = ((C8998xU2) this.f.remove(i2)).b;
                this.h = j - ((long) (bArr != null ? bArr.length : 0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int c(byte[] bArr, long j, long j2, long j3, long j4) {
        try {
            if (!((Boolean) this.a.a()).booleanValue()) {
                this.f.clear();
                this.h = 0L;
                return 0;
            }
            int i = this.g;
            this.g = i + 1;
            C8998xU2 c8998xU2 = new C8998xU2(i, bArr, j, j2, AbstractC9316yf3.c(j3, 0L), AbstractC9316yf3.c(j4, 0L));
            this.f.add(c8998xU2);
            long length = this.h + ((long) bArr.length);
            this.h = length;
            if (length > this.c * ((long) 32)) {
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    ((C8998xU2) it.next()).b = null;
                }
                this.h = 0L;
            }
            return c8998xU2.a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d(long j) {
        if (this.i.isEmpty()) {
            return 0L;
        }
        double d = j;
        return Math.round(((d / 60000.0d) + 1.0d) * ((Number) AbstractC6552oM.j0(this.i).get(this.i.d() / 2)).doubleValue() * d);
    }

    public final synchronized void e(float f, int i, String str) {
        Object next;
        try {
            Iterator it = this.f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C8998xU2) next).a != i);
            C8998xU2 c8998xU2 = (C8998xU2) next;
            if (c8998xU2 == null) {
                return;
            }
            c8998xU2.g = 2;
            c8998xU2.h = AbstractC5868ln2.s0(str).toString();
            c8998xU2.i = f;
        } catch (Throwable th) {
            throw th;
        }
    }
}
