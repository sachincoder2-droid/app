package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0742Hd implements Appendable {
    public final StringBuilder O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ArrayList S;

    public C0742Hd() {
        this.O = new StringBuilder(16);
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
    }

    public final void a(C7192qj2 c7192qj2, int i, int i2) {
        this.P.add(new C0638Gd(c7192qj2, i, i2, 8));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0950Jd) {
            b((C0950Jd) charSequence);
        } else {
            this.O.append(charSequence);
        }
        return this;
    }

    public final void b(C0950Jd c0950Jd) {
        StringBuilder sb = this.O;
        int length = sb.length();
        sb.append(c0950Jd.O);
        List list = c0950Jd.P;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0846Id c0846Id = (C0846Id) list.get(i);
                a((C7192qj2) c0846Id.a, c0846Id.b + length, c0846Id.c + length);
            }
        }
        List list2 = c0950Jd.Q;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C0846Id c0846Id2 = (C0846Id) list2.get(i2);
                this.Q.add(new C0638Gd((C7518ry1) c0846Id2.a, c0846Id2.b + length, c0846Id2.c + length, 8));
            }
        }
        List list3 = c0950Jd.R;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                C0846Id c0846Id3 = (C0846Id) list3.get(i3);
                this.R.add(new C0638Gd(c0846Id3.a, c0846Id3.b + length, c0846Id3.c + length, c0846Id3.d));
            }
        }
    }

    public final void c(String str) {
        this.O.append(str);
    }

    public final void d() {
        ArrayList arrayList = this.S;
        if (!(!arrayList.isEmpty())) {
            throw new IllegalStateException("Nothing to pop.".toString());
        }
        ((C0638Gd) arrayList.remove(arrayList.size() - 1)).c = this.O.length();
    }

    public final void e(int i) {
        ArrayList arrayList = this.S;
        if (i < arrayList.size()) {
            while (arrayList.size() - 1 >= i) {
                d();
            }
        } else {
            throw new IllegalStateException((i + " should be less than " + arrayList.size()).toString());
        }
    }

    public final int f(C7192qj2 c7192qj2) {
        C0638Gd c0638Gd = new C0638Gd(c7192qj2, this.O.length(), 0, 12);
        ArrayList arrayList = this.S;
        arrayList.add(c0638Gd);
        this.P.add(c0638Gd);
        return arrayList.size() - 1;
    }

    public final C0950Jd g() {
        StringBuilder sb = this.O;
        String string = sb.toString();
        ArrayList arrayList = this.P;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((C0638Gd) arrayList.get(i)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.Q;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList4.add(((C0638Gd) arrayList3.get(i2)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.R;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i3 = 0; i3 < size3; i3++) {
            arrayList6.add(((C0638Gd) arrayList5.get(i3)).a(sb.length()));
        }
        return new C0950Jd(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        ?? arrayList;
        ?? arrayList2;
        ?? r5;
        boolean z = charSequence instanceof C0950Jd;
        StringBuilder sb = this.O;
        if (z) {
            C0950Jd c0950Jd = (C0950Jd) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c0950Jd.O, i, i2);
            List listB = AbstractC1054Kd.b(c0950Jd, i, i2);
            if (listB != null) {
                int size = listB.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0846Id c0846Id = (C0846Id) listB.get(i3);
                    a((C7192qj2) c0846Id.a, c0846Id.b + length, c0846Id.c + length);
                }
            }
            String str = c0950Jd.O;
            if (i == i2 || (arrayList = c0950Jd.Q) == 0) {
                arrayList = 0;
            } else if (i != 0 || i2 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj = arrayList.get(i4);
                    C0846Id c0846Id2 = (C0846Id) obj;
                    if (AbstractC1054Kd.c(i, i2, c0846Id2.b, c0846Id2.c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    C0846Id c0846Id3 = (C0846Id) arrayList3.get(i5);
                    arrayList.add(new C0846Id(c0846Id3.a, AbstractC9316yf3.i(c0846Id3.b, i, i2) - i, AbstractC9316yf3.i(c0846Id3.c, i, i2) - i));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    C0846Id c0846Id4 = (C0846Id) arrayList.get(i6);
                    this.Q.add(new C0638Gd((C7518ry1) c0846Id4.a, c0846Id4.b + length, c0846Id4.c + length, 8));
                }
            }
            if (i == i2 || (arrayList2 = c0950Jd.R) == 0) {
                r5 = 0;
            } else {
                if (i != 0 || i2 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        Object obj2 = arrayList2.get(i7);
                        C0846Id c0846Id5 = (C0846Id) obj2;
                        if (AbstractC1054Kd.c(i, i2, c0846Id5.b, c0846Id5.c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        C0846Id c0846Id6 = (C0846Id) arrayList4.get(i8);
                        arrayList2.add(new C0846Id(c0846Id6.a, AbstractC9316yf3.i(c0846Id6.b, i, i2) - i, AbstractC9316yf3.i(c0846Id6.c, i, i2) - i, c0846Id6.d));
                    }
                }
                r5 = arrayList2;
            }
            if (r5 != 0) {
                int size7 = r5.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    C0846Id c0846Id7 = (C0846Id) r5.get(i9);
                    this.R.add(new C0638Gd(c0846Id7.a, c0846Id7.b + length, c0846Id7.c + length, c0846Id7.d));
                }
            }
        } else {
            sb.append(charSequence, i, i2);
        }
        return this;
    }

    public C0742Hd(C0950Jd c0950Jd) {
        this();
        b(c0950Jd);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.O.append(c);
        return this;
    }
}
