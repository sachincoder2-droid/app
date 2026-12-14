package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: zF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9471zF {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final Set f;
    public final Set g;
    public final String h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C9471zF() {
        V50 v50 = V50.O;
        this(200, 0, true, 200, false, v50, v50, "");
    }

    public static C9471zF a(C9471zF c9471zF, int i, int i2, boolean z, int i3, boolean z2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, String str, int i4) {
        int i5 = (i4 & 1) != 0 ? c9471zF.a : i;
        int i6 = (i4 & 2) != 0 ? c9471zF.b : i2;
        boolean z3 = (i4 & 4) != 0 ? c9471zF.c : z;
        int i7 = (i4 & 8) != 0 ? c9471zF.d : i3;
        boolean z4 = (i4 & 16) != 0 ? c9471zF.e : z2;
        Set set = (i4 & 32) != 0 ? c9471zF.f : linkedHashSet;
        Set set2 = (i4 & 64) != 0 ? c9471zF.g : linkedHashSet2;
        String str2 = (i4 & 128) != 0 ? c9471zF.h : str;
        c9471zF.getClass();
        return new C9471zF(i5, i6, z3, i7, z4, set, set2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9471zF)) {
            return false;
        }
        C9471zF c9471zF = (C9471zF) obj;
        return this.a == c9471zF.a && this.b == c9471zF.b && this.c == c9471zF.c && this.d == c9471zF.d && this.e == c9471zF.e && AbstractC2894ag3.b(this.f, c9471zF.f) && AbstractC2894ag3.b(this.g, c9471zF.g) && AbstractC2894ag3.b(this.h, c9471zF.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + AbstractC7055qD2.i(AbstractC0707Gu0.q(this.d, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31), 31, this.e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChessProfile(rating=");
        sb.append(this.a);
        sb.append(", gamesPlayed=");
        sb.append(this.b);
        sb.append(", auto=");
        sb.append(this.c);
        sb.append(", manualElo=");
        sb.append(this.d);
        sb.append(", coach=");
        sb.append(this.e);
        sb.append(", stepsDone=");
        sb.append(this.f);
        sb.append(", puzzlesDone=");
        sb.append(this.g);
        sb.append(", lessonStep=");
        return NK.h(sb, this.h, ")");
    }

    public C9471zF(int i, int i2, boolean z, int i3, boolean z2, Set set, Set set2, String str) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = z2;
        this.f = set;
        this.g = set2;
        this.h = str;
    }
}
