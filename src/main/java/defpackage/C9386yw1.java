package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* JADX INFO: renamed from: yw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9386yw1 {
    public final OutputConfiguration a;
    public long b = 1;

    public C9386yw1(OutputConfiguration outputConfiguration) {
        this.a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9386yw1)) {
            return false;
        }
        C9386yw1 c9386yw1 = (C9386yw1) obj;
        return Objects.equals(this.a, c9386yw1.a) && this.b == c9386yw1.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 31;
        return Long.hashCode(this.b) ^ ((iHashCode << 5) - iHashCode);
    }
}
