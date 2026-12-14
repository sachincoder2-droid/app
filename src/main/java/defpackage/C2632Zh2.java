package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Zh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2632Zh2 {
    public static final C2632Zh2 c = new C2632Zh2(8, 0);
    public final int a;
    public final int b;

    public C2632Zh2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final String a() {
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)}, 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2632Zh2)) {
            return false;
        }
        C2632Zh2 c2632Zh2 = (C2632Zh2) obj;
        return this.a == c2632Zh2.a && this.b == c2632Zh2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TimeOfDay(hour=");
        sb.append(this.a);
        sb.append(", minute=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
