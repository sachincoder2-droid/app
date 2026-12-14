package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: Ey1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0516Ey1 implements Comparable {
    public static final String P = File.separator;
    public final C1849Ru O;

    public C0516Ey1(C1849Ru c1849Ru) {
        this.O = c1849Ru;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = AbstractC3240c.a(this);
        C1849Ru c1849Ru = this.O;
        if (iA == -1) {
            iA = 0;
        } else if (iA < c1849Ru.d() && c1849Ru.i(iA) == 92) {
            iA++;
        }
        int iD = c1849Ru.d();
        int i = iA;
        while (iA < iD) {
            if (c1849Ru.i(iA) == 47 || c1849Ru.i(iA) == 92) {
                arrayList.add(c1849Ru.m(i, iA));
                i = iA + 1;
            }
            iA++;
        }
        if (i < c1849Ru.d()) {
            arrayList.add(c1849Ru.m(i, c1849Ru.d()));
        }
        return arrayList;
    }

    public final String b() {
        C1849Ru c1849Ru = AbstractC3240c.a;
        C1849Ru c1849Ru2 = AbstractC3240c.a;
        C1849Ru c1849RuN = this.O;
        c1849RuN.getClass();
        int iJ = c1849RuN.j(-1234567890, c1849Ru2.O);
        if (iJ == -1) {
            C1849Ru c1849Ru3 = AbstractC3240c.b;
            c1849RuN.getClass();
            iJ = c1849RuN.j(-1234567890, c1849Ru3.O);
        }
        if (iJ != -1) {
            c1849RuN = C1849Ru.n(c1849RuN, iJ + 1, 0, 2);
        } else if (g() != null && c1849RuN.d() == 2) {
            c1849RuN = C1849Ru.R;
        }
        return c1849RuN.p();
    }

    public final C0516Ey1 c() {
        C1849Ru c1849Ru = AbstractC3240c.d;
        C1849Ru c1849Ru2 = this.O;
        if (AbstractC2894ag3.b(c1849Ru2, c1849Ru)) {
            return null;
        }
        C1849Ru c1849Ru3 = AbstractC3240c.a;
        if (AbstractC2894ag3.b(c1849Ru2, c1849Ru3)) {
            return null;
        }
        C1849Ru c1849Ru4 = AbstractC3240c.b;
        if (AbstractC2894ag3.b(c1849Ru2, c1849Ru4)) {
            return null;
        }
        C1849Ru c1849Ru5 = AbstractC3240c.e;
        int iD = c1849Ru2.d();
        byte[] bArr = c1849Ru5.O;
        if (c1849Ru2.k(iD - bArr.length, c1849Ru5, bArr.length) && (c1849Ru2.d() == 2 || c1849Ru2.k(c1849Ru2.d() - 3, c1849Ru3, 1) || c1849Ru2.k(c1849Ru2.d() - 3, c1849Ru4, 1))) {
            return null;
        }
        c1849Ru2.getClass();
        int iJ = c1849Ru2.j(-1234567890, c1849Ru3.O);
        if (iJ == -1) {
            c1849Ru2.getClass();
            iJ = c1849Ru2.j(-1234567890, c1849Ru4.O);
        }
        if (iJ == 2 && g() != null) {
            if (c1849Ru2.d() == 3) {
                return null;
            }
            return new C0516Ey1(C1849Ru.n(c1849Ru2, 0, 3, 1));
        }
        if (iJ == 1 && c1849Ru2.k(0, c1849Ru4, c1849Ru4.d())) {
            return null;
        }
        if (iJ != -1 || g() == null) {
            if (iJ == -1) {
                return new C0516Ey1(c1849Ru);
            }
            return iJ == 0 ? new C0516Ey1(C1849Ru.n(c1849Ru2, 0, 1, 1)) : new C0516Ey1(C1849Ru.n(c1849Ru2, 0, iJ, 1));
        }
        if (c1849Ru2.d() == 2) {
            return null;
        }
        return new C0516Ey1(C1849Ru.n(c1849Ru2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.O.compareTo(((C0516Ey1) obj).O);
    }

    public final C0516Ey1 d(C0516Ey1 c0516Ey1) {
        int iA = AbstractC3240c.a(this);
        C1849Ru c1849Ru = this.O;
        C0516Ey1 c0516Ey2 = iA == -1 ? null : new C0516Ey1(c1849Ru.m(0, iA));
        c0516Ey1.getClass();
        int iA2 = AbstractC3240c.a(c0516Ey1);
        C1849Ru c1849Ru2 = c0516Ey1.O;
        if (!AbstractC2894ag3.b(c0516Ey2, iA2 != -1 ? new C0516Ey1(c1849Ru2.m(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + c0516Ey1).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = c0516Ey1.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && AbstractC2894ag3.b(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && c1849Ru.d() == c1849Ru2.d()) {
            return C7057qE0.m(".", false);
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(AbstractC3240c.e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + c0516Ey1).toString());
        }
        C0702Gt c0702Gt = new C0702Gt();
        C1849Ru c1849RuC = AbstractC3240c.c(c0516Ey1);
        if (c1849RuC == null && (c1849RuC = AbstractC3240c.c(this)) == null) {
            c1849RuC = AbstractC3240c.f(P);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            c0702Gt.W(AbstractC3240c.e);
            c0702Gt.W(c1849RuC);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            c0702Gt.W((C1849Ru) arrayListA.get(i));
            c0702Gt.W(c1849RuC);
            i++;
        }
        return AbstractC3240c.d(c0702Gt, false);
    }

    public final C0516Ey1 e(String str) {
        C0702Gt c0702Gt = new C0702Gt();
        c0702Gt.v0(str);
        return AbstractC3240c.b(this, AbstractC3240c.d(c0702Gt, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0516Ey1) && AbstractC2894ag3.b(((C0516Ey1) obj).O, this.O);
    }

    public final File f() {
        return new File(this.O.p());
    }

    public final Character g() {
        C1849Ru c1849Ru = AbstractC3240c.a;
        C1849Ru c1849Ru2 = this.O;
        if (C1849Ru.g(c1849Ru2, c1849Ru) != -1 || c1849Ru2.d() < 2 || c1849Ru2.i(1) != 58) {
            return null;
        }
        char cI = (char) c1849Ru2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final String toString() {
        return this.O.p();
    }
}
