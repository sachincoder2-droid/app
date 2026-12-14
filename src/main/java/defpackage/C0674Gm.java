package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: renamed from: Gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0674Gm {
    public final String a;
    public final byte[] b;
    public final EnumC3337cL1 c;

    public C0674Gm(String str, byte[] bArr, EnumC3337cL1 enumC3337cL1) {
        this.a = str;
        this.b = bArr;
        this.c = enumC3337cL1;
    }

    public static C7398rW2 a() {
        C7398rW2 c7398rW2 = new C7398rW2(10, false);
        c7398rW2.R = EnumC3337cL1.O;
        return c7398rW2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0674Gm)) {
            return false;
        }
        C0674Gm c0674Gm = (C0674Gm) obj;
        return this.a.equals(c0674Gm.a) && Arrays.equals(this.b, c0674Gm.b) && this.c.equals(c0674Gm.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        return "TransportContext(" + this.a + ", " + this.c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
