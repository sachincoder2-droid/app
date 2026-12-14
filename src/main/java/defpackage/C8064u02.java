package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: u02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8064u02 extends AbstractC8332v02 {
    public final Uri a;

    public C8064u02(Uri uri) {
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8064u02) && AbstractC2894ag3.b(this.a, ((C8064u02) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(uri=" + this.a + ")";
    }
}
