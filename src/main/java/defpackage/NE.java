package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NE {
    public final DI a;
    public final int[] b;
    public final int c;
    public final List d;
    public final LI e;
    public final int f;
    public final boolean g;

    public NE(DI di, int[] iArr, int i, List list, LI li, int i2, boolean z) {
        this.a = di;
        this.b = iArr;
        this.c = i;
        this.d = list;
        this.e = li;
        this.f = i2;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NE)) {
            return false;
        }
        NE ne = (NE) obj;
        return AbstractC2894ag3.b(this.a, ne.a) && AbstractC2894ag3.b(this.b, ne.b) && this.c == ne.c && AbstractC2894ag3.b(this.d, ne.d) && AbstractC2894ag3.b(this.e, ne.e) && this.f == ne.f && this.g == ne.g;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.d, AbstractC0707Gu0.q(this.c, (Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31), 31);
        LI li = this.e;
        return Boolean.hashCode(this.g) + AbstractC0707Gu0.q(this.f, (iE + (li == null ? 0 : li.hashCode())) * 31, 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        StringBuilder sb = new StringBuilder("LessonView(step=");
        sb.append(this.a);
        sb.append(", board=");
        sb.append(string);
        sb.append(", sideToMove=");
        sb.append(this.c);
        sb.append(", legal=");
        sb.append(this.d);
        sb.append(", verdict=");
        sb.append(this.e);
        sb.append(", lastMove=");
        sb.append(this.f);
        sb.append(", showingWrong=");
        return PU1.e(sb, this.g, ")");
    }
}
