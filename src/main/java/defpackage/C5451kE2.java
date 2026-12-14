package defpackage;

import java.io.File;

/* JADX INFO: renamed from: kE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5451kE2 {
    public final File a;
    public final int b;
    public final String c;

    public C5451kE2(File file, int i, String str) {
        this.a = file;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5451kE2)) {
            return false;
        }
        C5451kE2 c5451kE2 = (C5451kE2) obj;
        return AbstractC2894ag3.b(this.a, c5451kE2.a) && this.b == c5451kE2.b && AbstractC2894ag3.b(this.c, c5451kE2.c);
    }

    public final int hashCode() {
        File file = this.a;
        int iQ = AbstractC0707Gu0.q(this.b, (file == null ? 0 : file.hashCode()) * 31, 31);
        String str = this.c;
        return iQ + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Export(file=");
        sb.append(this.a);
        sb.append(", rows=");
        sb.append(this.b);
        sb.append(", error=");
        return NK.h(sb, this.c, ")");
    }
}
