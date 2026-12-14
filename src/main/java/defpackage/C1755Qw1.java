package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: Qw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1755Qw1 {
    public final boolean a;
    public float f;
    public int h;
    public long j;
    public float k;
    public long l;
    public final long b = 15000;
    public final long c = 8000;
    public EnumC1651Pw1 d = EnumC1651Pw1.O;
    public int e = 1;
    public String g = "";
    public final C8791wi i = new C8791wi();

    public C1755Qw1(long j, boolean z) {
        this.a = z;
        this.j = j;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x018a  */
    /* JADX WARN: Code duplicated, block: B:98:0x018d  */
    public final EnumC1651Pw1 a(C1547Ow1 c1547Ow1, long j) {
        int i;
        EnumC1651Pw1 enumC1651Pw1;
        Iterator it;
        int i2;
        ListIterator listIterator;
        Object objPrevious;
        String str;
        float fFloatValue;
        if (this.d.a()) {
            return this.d;
        }
        this.h++;
        EnumC2866ab0 enumC2866ab0 = EnumC2866ab0.R;
        EnumC2866ab0 enumC2866ab1 = c1547Ow1.b;
        boolean z = (enumC2866ab1 == null || enumC2866ab1 == enumC2866ab0) ? false : true;
        C8791wi c8791wi = this.i;
        if (z) {
            c8791wi.h(c1547Ow1);
            while (c8791wi.Q > Math.max(3, 4)) {
                c8791wi.o();
            }
        }
        EnumC1651Pw1 enumC1651Pw2 = EnumC1651Pw1.Q;
        if (c1547Ow1.a == 0 || enumC2866ab1 == null) {
            i = 1;
        } else if (enumC2866ab1 == enumC2866ab0) {
            i = 2;
        } else if (c1547Ow1.a()) {
            i = 5;
        } else {
            i = this.d == enumC1651Pw2 ? 4 : 3;
        }
        this.e = i;
        int iOrdinal = this.d.ordinal();
        EnumC1651Pw1 enumC1651Pw3 = EnumC1651Pw1.T;
        EnumC1651Pw1 enumC1651Pw4 = EnumC1651Pw1.R;
        if (iOrdinal == 0 || iOrdinal == 1) {
            List listM0 = AbstractC6552oM.m0(3, c8791wi);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM0) {
                C1547Ow1 c1547Ow2 = (C1547Ow1) obj;
                if (c1547Ow2.c) {
                    if (c1547Ow2.b == EnumC2866ab0.O) {
                        arrayList.add(obj);
                    }
                }
            }
            this.f = AbstractC9316yf3.e(arrayList.size() / 2, 1.0f);
            if (arrayList.size() >= 2) {
                if (!this.a) {
                    this.d = enumC1651Pw4;
                    this.e = 6;
                    this.f = 1.0f;
                    return enumC1651Pw4;
                }
                this.d = enumC1651Pw2;
                this.e = 4;
                this.f = 0.0f;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Float.valueOf(((C1547Ow1) it2.next()).d));
                }
                if (arrayList2.isEmpty()) {
                    fFloatValue = 0.0f;
                } else {
                    List listJ0 = AbstractC6552oM.j0(arrayList2);
                    fFloatValue = ((Number) listJ0.get(listJ0.size() / 2)).floatValue();
                }
                this.k = fFloatValue;
                this.l = j;
                return this.d;
            }
            if (listM0.isEmpty()) {
                enumC1651Pw1 = EnumC1651Pw1.O;
                break;
            }
            Iterator it3 = listM0.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    enumC1651Pw1 = EnumC1651Pw1.O;
                    break;
                }
                if (((C1547Ow1) it3.next()).c) {
                    enumC1651Pw1 = EnumC1651Pw1.P;
                    break;
                }
            }
            this.d = enumC1651Pw1;
            List listM1 = AbstractC6552oM.m0(4, c8791wi);
            if (listM1.size() >= 4) {
                if (listM1.isEmpty()) {
                    if (listM1.isEmpty()) {
                        i2 = 0;
                    } else {
                        it = listM1.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            if (!((C1547Ow1) it.next()).a() && (i3 = i3 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                        i2 = i3;
                    }
                    if (i2 >= 3) {
                        listIterator = listM1.listIterator(listM1.size());
                        do {
                            if (listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!(!AbstractC8011tn2.o(((C1547Ow1) objPrevious).e)));
                        C1547Ow1 c1547Ow3 = (C1547Ow1) objPrevious;
                        str = c1547Ow3 != null ? c1547Ow3.e : null;
                        if (str == null) {
                            str = "";
                        }
                        this.g = str;
                        EnumC1651Pw1 enumC1651Pw5 = EnumC1651Pw1.S;
                        this.d = enumC1651Pw5;
                        this.e = 5;
                        return enumC1651Pw5;
                    }
                } else {
                    Iterator it4 = listM1.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            if (listM1.isEmpty()) {
                                i2 = 0;
                            } else {
                                it = listM1.iterator();
                                int i4 = 0;
                                while (it.hasNext()) {
                                    if (!((C1547Ow1) it.next()).a()) {
                                    }
                                }
                                i2 = i4;
                            }
                            if (i2 >= 3) {
                                listIterator = listM1.listIterator(listM1.size());
                                do {
                                    if (listIterator.hasPrevious()) {
                                        objPrevious = null;
                                        break;
                                    }
                                    objPrevious = listIterator.previous();
                                } while (!(!AbstractC8011tn2.o(((C1547Ow1) objPrevious).e)));
                                C1547Ow1 c1547Ow4 = (C1547Ow1) objPrevious;
                                if (c1547Ow4 != null) {
                                }
                                if (str == null) {
                                    str = "";
                                }
                                this.g = str;
                                EnumC1651Pw1 enumC1651Pw6 = EnumC1651Pw1.S;
                                this.d = enumC1651Pw6;
                                this.e = 5;
                                return enumC1651Pw6;
                            }
                        } else if (((C1547Ow1) it4.next()).c) {
                        }
                    }
                }
            }
        } else if (iOrdinal == 2) {
            if (c1547Ow1.c && enumC2866ab1 != null && enumC2866ab1 != enumC2866ab0) {
                float fAbs = Math.abs(c1547Ow1.d - this.k);
                this.f = AbstractC9316yf3.h(fAbs / 0.2f, 0.0f, 1.0f);
                if (fAbs >= 0.2f) {
                    this.d = enumC1651Pw4;
                    this.e = 6;
                    this.f = 1.0f;
                    return enumC1651Pw4;
                }
            }
            if (j - this.l > this.c) {
                this.d = enumC1651Pw3;
                return enumC1651Pw3;
            }
        }
        if (j - this.j <= this.b) {
            return this.d;
        }
        this.d = enumC1651Pw3;
        return enumC1651Pw3;
    }

    public final EnumC1651Pw1 b(long j) {
        if (this.d.a()) {
            return this.d;
        }
        long j2 = j - this.j;
        long j3 = this.b;
        EnumC1651Pw1 enumC1651Pw1 = EnumC1651Pw1.T;
        if (j2 > j3) {
            this.d = enumC1651Pw1;
            return enumC1651Pw1;
        }
        EnumC1651Pw1 enumC1651Pw2 = this.d;
        if (enumC1651Pw2 != EnumC1651Pw1.Q || j - this.l <= this.c) {
            return enumC1651Pw2;
        }
        this.d = enumC1651Pw1;
        return enumC1651Pw1;
    }
}
