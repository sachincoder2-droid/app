package defpackage;

/* JADX INFO: renamed from: i32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4866i32 {
    public final EnumC5338jp0 a;
    public final long b;
    public final int c;
    public final boolean d;

    public C4866i32(EnumC5338jp0 enumC5338jp0, long j, int i, boolean z) {
        this.a = enumC5338jp0;
        this.b = j;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4866i32)) {
            return false;
        }
        C4866i32 c4866i32 = (C4866i32) obj;
        return this.a == c4866i32.a && C1935Sp1.c(this.b, c4866i32.b) && this.c == c4866i32.c && this.d == c4866i32.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.j(this.c, PU1.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append((Object) C1935Sp1.k(this.b));
        sb.append(", anchor=");
        int i = this.c;
        if (i == 1) {
            str = "Left";
        } else if (i != 2) {
            str = i != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb.append(str);
        sb.append(", visible=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }
}
