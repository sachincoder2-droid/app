package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6129mm {
    public static final C6129mm c;
    public static final C6129mm d;
    public static final C6129mm e;
    public static final C6129mm f;
    public static final C6129mm g;
    public static final C6129mm h;
    public static final C6129mm i;
    public static final HashSet j;
    public static final List k;
    public final int a;
    public final String b;

    static {
        C6129mm c6129mm = new C6129mm(4, "SD");
        c = c6129mm;
        C6129mm c6129mm2 = new C6129mm(5, "HD");
        d = c6129mm2;
        C6129mm c6129mm3 = new C6129mm(6, "FHD");
        e = c6129mm3;
        C6129mm c6129mm4 = new C6129mm(8, "UHD");
        f = c6129mm4;
        C6129mm c6129mm5 = new C6129mm(0, "LOWEST");
        g = c6129mm5;
        C6129mm c6129mm6 = new C6129mm(1, "HIGHEST");
        h = c6129mm6;
        i = new C6129mm(-1, "NONE");
        j = new HashSet(Arrays.asList(c6129mm5, c6129mm6, c6129mm, c6129mm2, c6129mm3, c6129mm4));
        k = Arrays.asList(c6129mm4, c6129mm3, c6129mm2, c6129mm);
    }

    public C6129mm(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6129mm)) {
            return false;
        }
        C6129mm c6129mm = (C6129mm) obj;
        return this.a == c6129mm.a && this.b.equals(c6129mm.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConstantQuality{value=");
        sb.append(this.a);
        sb.append(", name=");
        return NK.h(sb, this.b, "}");
    }
}
