package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: cx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3497cx0 extends AbstractC3764dx0 {
    public final byte[] a;

    public C3497cx0(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3497cx0) && AbstractC2894ag3.b(this.a, ((C3497cx0) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC6079mb1.e("Image(bytes=", Arrays.toString(this.a), ")");
    }
}
