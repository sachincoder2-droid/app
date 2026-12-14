package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Pj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1600Pj2 {
    public final long a;
    public final float[] b;
    public int c = 1;

    public C1600Pj2(long j, float[] fArr) {
        this.a = j;
        this.b = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1600Pj2)) {
            return false;
        }
        C1600Pj2 c1600Pj2 = (C1600Pj2) obj;
        return this.a == c1600Pj2.a && AbstractC2894ag3.b(this.b, c1600Pj2.b) && this.c == c1600Pj2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Cluster(id=" + this.a + ", centroid=" + Arrays.toString(this.b) + ", count=" + this.c + ")";
    }
}
