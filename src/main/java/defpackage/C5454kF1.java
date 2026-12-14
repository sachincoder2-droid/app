package defpackage;

/* JADX INFO: renamed from: kF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5454kF1 {
    public static final C5454kF1 c = new C5454kF1(0, false);
    public final boolean a;
    public final int b;

    public C5454kF1() {
        this.a = false;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5454kF1)) {
            return false;
        }
        C5454kF1 c5454kF1 = (C5454kF1) obj;
        return this.a == c5454kF1.a && this.b == c5454kF1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.a + ", emojiSupportMatch=" + ((Object) E50.a(this.b)) + ')';
    }

    public C5454kF1(int i, boolean z) {
        this.a = z;
        this.b = i;
    }
}
