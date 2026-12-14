package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9076xm {
    public final int a;
    public final EnumC6948pp2 b;
    public final long c;

    public C9076xm(int i, EnumC6948pp2 enumC6948pp2, long j) {
        if (i == 0) {
            throw new NullPointerException("Null configType");
        }
        this.a = i;
        this.b = enumC6948pp2;
        this.c = j;
    }

    public static C9076xm a(int i, int i2, Size size, C0362Dm c0362Dm) {
        int i3;
        if (i2 == 35) {
            i3 = 2;
        } else if (i2 == 256) {
            i3 = 3;
        } else {
            i3 = i2 == 32 ? 4 : 1;
        }
        EnumC6948pp2 enumC6948pp2 = EnumC6948pp2.NOT_SUPPORT;
        int iA = AbstractC2504Yb2.a(size);
        if (i == 1) {
            if (iA <= AbstractC2504Yb2.a((Size) c0362Dm.b.get(Integer.valueOf(i2)))) {
                enumC6948pp2 = EnumC6948pp2.s720p;
            } else {
                if (iA <= AbstractC2504Yb2.a((Size) c0362Dm.d.get(Integer.valueOf(i2)))) {
                    enumC6948pp2 = EnumC6948pp2.s1440p;
                }
            }
        } else if (iA <= AbstractC2504Yb2.a(c0362Dm.a)) {
            enumC6948pp2 = EnumC6948pp2.VGA;
        } else if (iA <= AbstractC2504Yb2.a(c0362Dm.c)) {
            enumC6948pp2 = EnumC6948pp2.PREVIEW;
        } else if (iA <= AbstractC2504Yb2.a(c0362Dm.e)) {
            enumC6948pp2 = EnumC6948pp2.RECORD;
        } else {
            if (iA <= AbstractC2504Yb2.a((Size) c0362Dm.f.get(Integer.valueOf(i2)))) {
                enumC6948pp2 = EnumC6948pp2.MAXIMUM;
            } else {
                Size size2 = (Size) c0362Dm.g.get(Integer.valueOf(i2));
                if (size2 != null) {
                    if (iA <= size2.getHeight() * size2.getWidth()) {
                        enumC6948pp2 = EnumC6948pp2.ULTRA_MAXIMUM;
                    }
                }
            }
        }
        return new C9076xm(i3, enumC6948pp2, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9076xm)) {
            return false;
        }
        C9076xm c9076xm = (C9076xm) obj;
        return AbstractC0094Ax.a(this.a, c9076xm.a) && this.b.equals(c9076xm.b) && this.c == c9076xm.c;
    }

    public final int hashCode() {
        int iC = (((AbstractC0094Ax.C(this.a) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return iC ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i = this.a;
        if (i == 1) {
            str = "PRIV";
        } else if (i == 2) {
            str = "YUV";
        } else if (i != 3) {
            str = i != 4 ? "null" : "RAW";
        } else {
            str = "JPEG";
        }
        sb.append(str);
        sb.append(", configSize=");
        sb.append(this.b);
        sb.append(", streamUseCase=");
        return AbstractC3708dj.i(this.c, "}", sb);
    }
}
