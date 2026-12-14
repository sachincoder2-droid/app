package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: lw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5904lw2 implements InterfaceC2405Xd {
    public static final C5904lw2 c = new C5904lw2(null);
    public final String b;

    public /* synthetic */ C5904lw2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5904lw2) {
            return I73.c(this.b, ((C5904lw2) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b});
    }
}
