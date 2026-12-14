package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* JADX INFO: renamed from: ww1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8850ww1 {
    public final OutputConfiguration a;
    public String b;
    public long c = 1;

    public C8850ww1(OutputConfiguration outputConfiguration) {
        this.a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8850ww1)) {
            return false;
        }
        C8850ww1 c8850ww1 = (C8850ww1) obj;
        return Objects.equals(this.a, c8850ww1.a) && this.c == c8850ww1.c && Objects.equals(this.b, c8850ww1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 31;
        int i = (iHashCode << 5) - iHashCode;
        String str = this.b;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i;
        return Long.hashCode(this.c) ^ ((iHashCode2 << 5) - iHashCode2);
    }
}
