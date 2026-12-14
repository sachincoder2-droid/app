package defpackage;

import java.io.File;

/* JADX INFO: renamed from: sv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7774sv1 extends E93 {
    public final File b;
    public final long c;
    public final int d;

    public C7774sv1(File file, long j, int i) {
        this.b = file;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7774sv1)) {
            return false;
        }
        C7774sv1 c7774sv1 = (C7774sv1) obj;
        return AbstractC2894ag3.b(this.b, c7774sv1.b) && this.c == c7774sv1.c && this.d == c7774sv1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + PU1.b(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(file=");
        sb.append(this.b);
        sb.append(", durationMs=");
        sb.append(this.c);
        sb.append(", packets=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
