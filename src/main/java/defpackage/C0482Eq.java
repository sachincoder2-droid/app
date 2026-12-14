package defpackage;

import android.graphics.ColorFilter;

/* JADX INFO: renamed from: Eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0482Eq {
    public final ColorFilter a;
    public final long b;
    public final int c;

    public C0482Eq(long j, int i, ColorFilter colorFilter) {
        this.a = colorFilter;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0482Eq)) {
            return false;
        }
        C0482Eq c0482Eq = (C0482Eq) obj;
        return C8427vM.c(this.b, c0482Eq.b) && We3.h(this.c, c0482Eq.c);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC2951au1.h(this.b, ", blendMode=", sb);
        int i = this.c;
        if (We3.h(i, 0)) {
            str = "Clear";
        } else if (We3.h(i, 1)) {
            str = "Src";
        } else if (We3.h(i, 2)) {
            str = "Dst";
        } else if (We3.h(i, 3)) {
            str = "SrcOver";
        } else if (We3.h(i, 4)) {
            str = "DstOver";
        } else if (We3.h(i, 5)) {
            str = "SrcIn";
        } else if (We3.h(i, 6)) {
            str = "DstIn";
        } else if (We3.h(i, 7)) {
            str = "SrcOut";
        } else if (We3.h(i, 8)) {
            str = "DstOut";
        } else if (We3.h(i, 9)) {
            str = "SrcAtop";
        } else if (We3.h(i, 10)) {
            str = "DstAtop";
        } else if (We3.h(i, 11)) {
            str = "Xor";
        } else if (We3.h(i, 12)) {
            str = "Plus";
        } else if (We3.h(i, 13)) {
            str = "Modulate";
        } else if (We3.h(i, 14)) {
            str = "Screen";
        } else if (We3.h(i, 15)) {
            str = "Overlay";
        } else if (We3.h(i, 16)) {
            str = "Darken";
        } else if (We3.h(i, 17)) {
            str = "Lighten";
        } else if (We3.h(i, 18)) {
            str = "ColorDodge";
        } else if (We3.h(i, 19)) {
            str = "ColorBurn";
        } else if (We3.h(i, 20)) {
            str = "HardLight";
        } else if (We3.h(i, 21)) {
            str = "Softlight";
        } else if (We3.h(i, 22)) {
            str = "Difference";
        } else if (We3.h(i, 23)) {
            str = "Exclusion";
        } else if (We3.h(i, 24)) {
            str = "Multiply";
        } else if (We3.h(i, 25)) {
            str = "Hue";
        } else if (We3.h(i, 26)) {
            str = "Saturation";
        } else if (We3.h(i, 27)) {
            str = "Color";
        } else {
            str = We3.h(i, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
