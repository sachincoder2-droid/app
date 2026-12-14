package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Mg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1274Mg0 implements InterfaceC1067Kg0 {
    public final float[] a;
    public final float[] b;

    public C1274Mg0(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero".toString());
        }
        this.a = fArr;
        this.b = fArr2;
    }

    @Override // defpackage.InterfaceC1067Kg0
    public final float a(float f) {
        return C0675Gm0.l(f, this.b, this.a);
    }

    @Override // defpackage.InterfaceC1067Kg0
    public final float b(float f) {
        return C0675Gm0.l(f, this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1274Mg0)) {
            return false;
        }
        C1274Mg0 c1274Mg0 = (C1274Mg0) obj;
        return Arrays.equals(this.a, c1274Mg0.a) && Arrays.equals(this.b, c1274Mg0.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FontScaleConverter{fromSpValues=" + Arrays.toString(this.a) + ", toDpValues=" + Arrays.toString(this.b) + '}';
    }
}
