package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: xd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9036xd1 {
    public final String a;
    public final Uri b;
    public final EnumC8768wd1 c;
    public final String d;
    public final long e;

    public C9036xd1(String str, Uri uri, EnumC8768wd1 enumC8768wd1, String str2, long j) {
        this.a = str;
        this.b = uri;
        this.c = enumC8768wd1;
        this.d = str2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9036xd1)) {
            return false;
        }
        C9036xd1 c9036xd1 = (C9036xd1) obj;
        return AbstractC2894ag3.b(this.a, c9036xd1.a) && AbstractC2894ag3.b(this.b, c9036xd1.b) && this.c == c9036xd1.c && AbstractC2894ag3.b(this.d, c9036xd1.d) && this.e == c9036xd1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC9355yo2.d((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaItem(name=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", mimeType=");
        sb.append(this.d);
        sb.append(", dateModified=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
