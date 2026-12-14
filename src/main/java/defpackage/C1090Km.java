package defpackage;

/* JADX INFO: renamed from: Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1090Km {
    public final String a;
    public final int b;
    public final C0878Il c;

    public C1090Km(String str, int i, C0878Il c0878Il) {
        this.a = str;
        this.b = i;
        this.c = c0878Il;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1090Km)) {
            return false;
        }
        C1090Km c1090Km = (C1090Km) obj;
        if (this.a.equals(c1090Km.a) && this.b == c1090Km.b) {
            C0878Il c0878Il = c1090Km.c;
            C0878Il c0878Il2 = this.c;
            if (c0878Il2 == null) {
                if (c0878Il == null) {
                    return true;
                }
            } else if (c0878Il2.equals(c0878Il)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003;
        C0878Il c0878Il = this.c;
        return iHashCode ^ (c0878Il == null ? 0 : c0878Il.hashCode());
    }

    public final String toString() {
        return "VideoMimeInfo{mimeType=" + this.a + ", profile=" + this.b + ", compatibleVideoProfile=" + this.c + "}";
    }
}
