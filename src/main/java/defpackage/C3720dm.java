package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3720dm {
    public final Uri a;

    public C3720dm(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3720dm)) {
            return false;
        }
        return this.a.equals(((C3720dm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "OutputResults{outputUri=" + this.a + "}";
    }
}
