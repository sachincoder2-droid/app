package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: jS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5236jS {
    public final Uri a;
    public final boolean b;

    public C5236jS(boolean z, Uri uri) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C5236jS.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C5236jS c5236jS = (C5236jS) obj;
        return AbstractC2894ag3.b(this.a, c5236jS.a) && this.b == c5236jS.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
