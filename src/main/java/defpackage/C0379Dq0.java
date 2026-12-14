package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Dq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0379Dq0 {
    public final int a;
    public final C8791wi b;

    public C0379Dq0(int i) {
        this.a = i;
        this.b = new C8791wi();
    }

    public void a(float f, String str, float f2) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!Qg3.j(str.charAt(i2))) {
                i++;
            }
        }
        if (i < 8 || f2 < 0.7f) {
            return;
        }
        Float fValueOf = Float.valueOf(f);
        C8791wi c8791wi = this.b;
        c8791wi.h(fValueOf);
        while (c8791wi.d() > this.a) {
            c8791wi.o();
        }
    }

    public synchronized String b(long j, long j2) {
        if (this.b.isEmpty()) {
            return "";
        }
        long j3 = this.a;
        long j4 = j - (j2 * j3);
        long j5 = (2500 * j3) + j;
        StringBuilder sb = new StringBuilder();
        int i = -1;
        int length = -1;
        for (C9607zk2 c9607zk2 : this.b) {
            int length2 = sb.length();
            sb.append(c9607zk2.a);
            long j6 = c9607zk2.b;
            if (j4 <= j6 && j6 <= j5) {
                if (i < 0) {
                    i = length2;
                }
                length = sb.length();
            }
        }
        if (i < 0) {
            return "";
        }
        if (!Qg3.j(sb.charAt(i))) {
            while (i > 0 && !Qg3.j(sb.charAt(i - 1))) {
                i--;
            }
        }
        if (!Qg3.j(sb.charAt(length - 1))) {
            while (length < sb.length() && !Qg3.j(sb.charAt(length))) {
                length++;
            }
        }
        return AbstractC5868ln2.s0(sb.substring(i, length)).toString();
    }

    public ArrayList c(long j) {
        if (j != Long.MIN_VALUE) {
            d(j);
        }
        C8791wi c8791wi = this.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c8791wi, 10));
        Iterator it = c8791wi.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0275Cq0) it.next()).b);
        }
        c8791wi.clear();
        return arrayList;
    }

    public void d(long j) {
        while (true) {
            C8791wi c8791wi = this.b;
            if (!(!c8791wi.isEmpty())) {
                return;
            }
            C0275Cq0 c0275Cq0 = (C0275Cq0) c8791wi.first();
            long j2 = c0275Cq0.a;
            byte[] bArr = c0275Cq0.b;
            long length = (((long) bArr.length) / 2) * 1000000000;
            int i = this.a;
            if ((length / ((long) i)) + j2 <= j) {
                c8791wi.o();
            } else {
                if (j2 >= j) {
                    return;
                }
                long j3 = ((((j - j2) * ((long) i)) + 999999999) / 1000000000) * ((long) 2);
                if (j3 < bArr.length) {
                    c8791wi.set(0, new C0275Cq0(AbstractC0450Ei.r(bArr, (int) j3, bArr.length), (((j3 / 2) * 1000000000) / ((long) i)) + j2));
                    return;
                }
                c8791wi.o();
            }
        }
    }

    public Float e() {
        C8791wi c8791wi = this.b;
        if (c8791wi.d() < 3) {
            return null;
        }
        List listJ0 = AbstractC6552oM.j0(c8791wi);
        return (Float) listJ0.get(listJ0.size() / 2);
    }

    public C0379Dq0(int i, boolean z) {
        switch (i) {
            case 2:
                this.a = 48;
                this.b = new C8791wi();
                break;
            case 3:
                this.a = 8;
                this.b = new C8791wi();
                break;
            default:
                this.a = 9;
                this.b = new C8791wi();
                break;
        }
    }
}
