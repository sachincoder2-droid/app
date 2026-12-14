package defpackage;

/* JADX INFO: renamed from: sO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7633sO1 {
    public static final C7633sO1 d = new C7633sO1(null, 0, true);
    public static final C7633sO1 e = new C7633sO1(null, -1, false);
    public final EnumC7365rO1 a;
    public final int b;
    public final boolean c;

    public C7633sO1(EnumC7365rO1 enumC7365rO1, int i, boolean z) {
        this.a = enumC7365rO1;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7633sO1)) {
            return false;
        }
        C7633sO1 c7633sO1 = (C7633sO1) obj;
        return this.a == c7633sO1.a && this.b == c7633sO1.b && this.c == c7633sO1.c;
    }

    public final int hashCode() {
        EnumC7365rO1 enumC7365rO1 = this.a;
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, (enumC7365rO1 == null ? 0 : enumC7365rO1.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Read(marker=");
        sb.append(this.a);
        sb.append(", replyFrom=");
        sb.append(this.b);
        sb.append(", decided=");
        return PU1.e(sb, this.c, ")");
    }
}
