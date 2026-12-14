package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ck2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3447ck2 extends AbstractC4250fk2 {
    public final byte[] a;
    public final int b;

    public C3447ck2(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3447ck2) {
                C3447ck2 c3447ck2 = (C3447ck2) obj;
                if (this.b != c3447ck2.b || !Arrays.equals(this.a, c3447ck2.a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + this.b;
    }

    public final String toString() {
        return AbstractC3708dj.l(AbstractC2868ab2.b("Audio(pcm=", Arrays.toString(this.a), ", sampleRate="), this.b, ")");
    }
}
