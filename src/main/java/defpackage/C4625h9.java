package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: h9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4625h9 {
    public final List a;
    public final List b;
    public final int[] c;
    public final int[][] d;
    public final boolean e;

    public C4625h9(ArrayList arrayList, List list, int[] iArr, int[][] iArr2, boolean z) {
        this.a = arrayList;
        this.b = list;
        this.c = iArr;
        this.d = iArr2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4625h9)) {
            return false;
        }
        C4625h9 c4625h9 = (C4625h9) obj;
        return AbstractC2894ag3.b(this.a, c4625h9.a) && AbstractC2894ag3.b(this.b, c4625h9.b) && AbstractC2894ag3.b(this.c, c4625h9.c) && AbstractC2894ag3.b(this.d, c4625h9.d) && this.e == c4625h9.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        String string2 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("Analysis(moves=");
        sb.append(this.a);
        sb.append(", turningPoints=");
        sb.append(this.b);
        sb.append(", averageLoss=");
        sb.append(string);
        sb.append(", counts=");
        sb.append(string2);
        sb.append(", complete=");
        return PU1.e(sb, this.e, ")");
    }
}
