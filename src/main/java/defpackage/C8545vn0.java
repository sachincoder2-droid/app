package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: vn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8545vn0 {
    public final float[] a;
    public final float b;
    public final String c;
    public final float[] d;

    public C8545vn0(float[] fArr, float f, String str, float[] fArr2) {
        this.a = fArr;
        this.b = f;
        this.c = str;
        this.d = fArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8545vn0)) {
            return false;
        }
        C8545vn0 c8545vn0 = (C8545vn0) obj;
        return AbstractC2894ag3.b(this.a, c8545vn0.a) && Float.compare(this.b, c8545vn0.b) == 0 && AbstractC2894ag3.b(this.c, c8545vn0.c) && AbstractC2894ag3.b(this.d, c8545vn0.d);
    }

    public final int hashCode() {
        float[] fArr = this.a;
        int iG = AbstractC1258Mc0.g(this.b, (fArr == null ? 0 : Arrays.hashCode(fArr)) * 31, 31);
        String str = this.c;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        float[] fArr2 = this.d;
        return iHashCode + (fArr2 != null ? Arrays.hashCode(fArr2) : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.a);
        String string2 = Arrays.toString(this.d);
        StringBuilder sbB = AbstractC2868ab2.b("Phrase(embedding=", string, ", voicedSeconds=");
        sbB.append(this.b);
        sbB.append(", problem=");
        return AbstractC1329Mu.j(sbB, this.c, ", speech=", string2, ")");
    }
}
