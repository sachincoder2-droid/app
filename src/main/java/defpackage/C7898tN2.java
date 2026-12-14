package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Arrays;

/* JADX INFO: renamed from: tN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7898tN2 {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;
    public final float[] e;
    public final String f;
    public final boolean g;
    public final int h;
    public final float i;
    public final C8434vN2 j;
    public final C0887In0 k;

    public C7898tN2(String str, String str2, float f, boolean z, float[] fArr, String str3, boolean z2, int i, float f2, C8434vN2 c8434vN2, C0887In0 c0887In0, int i2) {
        str3 = (i2 & 32) != 0 ? "" : str3;
        z2 = (i2 & 64) != 0 ? false : z2;
        f2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0.0f : f2;
        c8434vN2 = (i2 & 512) != 0 ? null : c8434vN2;
        c0887In0 = (i2 & 1024) != 0 ? null : c0887In0;
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = z;
        this.e = fArr;
        this.f = str3;
        this.g = z2;
        this.h = i;
        this.i = f2;
        this.j = c8434vN2;
        this.k = c0887In0;
    }

    public final boolean a() {
        C8434vN2 c8434vN2 = this.j;
        return (c8434vN2 == null || !c8434vN2.b() || AbstractC2894ag3.b(this.b, "boss")) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7898tN2)) {
            return false;
        }
        C7898tN2 c7898tN2 = (C7898tN2) obj;
        return AbstractC2894ag3.b(this.a, c7898tN2.a) && AbstractC2894ag3.b(this.b, c7898tN2.b) && Float.compare(this.c, c7898tN2.c) == 0 && this.d == c7898tN2.d && AbstractC2894ag3.b(this.e, c7898tN2.e) && AbstractC2894ag3.b(this.f, c7898tN2.f) && this.g == c7898tN2.g && this.h == c7898tN2.h && Float.compare(this.i, c7898tN2.i) == 0 && AbstractC2894ag3.b(this.j, c7898tN2.j) && AbstractC2894ag3.b(this.k, c7898tN2.k);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC1258Mc0.g(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d);
        float[] fArr = this.e;
        int iG = AbstractC1258Mc0.g(this.i, AbstractC0707Gu0.j(this.h, AbstractC7055qD2.i(AbstractC9355yo2.d((i + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31, this.f, 31), 31, this.g), 31), 31);
        C8434vN2 c8434vN2 = this.j;
        int iHashCode = (iG + (c8434vN2 == null ? 0 : c8434vN2.hashCode())) * 31;
        C0887In0 c0887In0 = this.k;
        return iHashCode + (c0887In0 != null ? c0887In0.hashCode() : 0);
    }

    public final String toString() {
        return "Match(name=" + this.a + ", role=" + this.b + ", similarity=" + this.c + ", matched=" + this.d + ", embedding=" + Arrays.toString(this.e) + ", candidate=" + this.f + ", held=" + this.g + ", confidence=" + AbstractC7055qD2.v(this.h) + ", voicedSec=" + this.i + ", tie=" + this.j + ", health=" + this.k + ")";
    }
}
