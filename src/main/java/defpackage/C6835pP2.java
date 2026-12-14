package defpackage;

import java.util.List;

/* JADX INFO: renamed from: pP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6835pP2 {
    public static final C6835pP2 f = new C6835pP2(AbstractC6820pM.i(new C6567oP2(1, 852.9d, -10.66d, 0.924d), new C6567oP2(1, 1342.8d, 2.33d, 1.96d), new C6567oP2(1, 2799.8d, -6.12d, 1.625d), new C6567oP2(2, 4676.1d, 9.22d, 0.42d)), 8.0d, 0.95d);
    public final List a;
    public final double b;
    public final double c;
    public final double d = 2.0d;
    public final double e = 80.0d;

    public C6835pP2(List list, double d, double d2) {
        this.a = list;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6835pP2)) {
            return false;
        }
        C6835pP2 c6835pP2 = (C6835pP2) obj;
        return AbstractC2894ag3.b(this.a, c6835pP2.a) && Double.compare(this.b, c6835pP2.b) == 0 && Double.compare(this.c, c6835pP2.c) == 0 && Double.compare(this.d, c6835pP2.d) == 0 && Double.compare(this.e, c6835pP2.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + AbstractC7055qD2.h(this.d, AbstractC7055qD2.h(this.c, AbstractC7055qD2.h(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Shape(bands=" + this.a + ", gainDb=" + this.b + ", ceiling=" + this.c + ", lookMs=" + this.d + ", releaseMs=" + this.e + ")";
    }
}
