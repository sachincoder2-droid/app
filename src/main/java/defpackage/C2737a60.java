package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: a60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2737a60 {
    public final B60 a;
    public final byte[] b;

    public C2737a60(B60 b60, byte[] bArr) {
        if (b60 == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = b60;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2737a60)) {
            return false;
        }
        C2737a60 c2737a60 = (C2737a60) obj;
        if (this.a.equals(c2737a60.a)) {
            return Arrays.equals(this.b, c2737a60.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
