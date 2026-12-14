package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class IP1 {
    public final Uri a;
    public final String b;
    public final String c;

    public IP1(Uri uri, String str, String str2) {
        this.a = uri;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IP1)) {
            return false;
        }
        IP1 ip1 = (IP1) obj;
        return AbstractC2894ag3.b(this.a, ip1.a) && AbstractC2894ag3.b(this.b, ip1.b) && AbstractC2894ag3.b(this.c, ip1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(uri=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        return NK.h(sb, this.c, ")");
    }
}
