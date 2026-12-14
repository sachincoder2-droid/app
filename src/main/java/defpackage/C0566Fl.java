package defpackage;

/* JADX INFO: renamed from: Fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0566Fl {
    public final int a;
    public final int b;
    public final C3229bx c;

    public C0566Fl(int i, int i2, C3229bx c3229bx) {
        this.a = i;
        this.b = i2;
        this.c = c3229bx;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0566Fl)) {
            return false;
        }
        C0566Fl c0566Fl = (C0566Fl) obj;
        return this.a == c0566Fl.a && this.b == c0566Fl.b && this.c.equals(c0566Fl.c);
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.a + ", rotationDegrees=" + this.b + ", completer=" + this.c + "}";
    }
}
