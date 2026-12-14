package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: renamed from: fs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4282fs2 {
    public static final LQ1 e = new LQ1("^DIRECT-[A-Za-z0-9]{2}.*$");
    public static final LQ1 f = new LQ1("^DIRECT-[A-Za-z0-9]{2}-MayaTap[A-Za-z0-9]{4}$");
    public final String a;
    public final String b;
    public final int c;
    public final byte[] d;

    public C4282fs2(String str, String str2, int i, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = Arrays.copyOf(bArr, bArr.length);
    }

    public final boolean equals(Object obj) {
        byte[] bArr;
        if (obj instanceof C4282fs2) {
            C4282fs2 c4282fs2 = (C4282fs2) obj;
            if (AbstractC2894ag3.b(c4282fs2.a, this.a) && AbstractC2894ag3.b(c4282fs2.b, this.b) && c4282fs2.c == this.c && (bArr = this.d) != null && bArr.length == 16 && MessageDigest.isEqual(c4282fs2.d, bArr)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TapCredentials(net=");
        sb.append(this.a);
        sb.append(", port=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
