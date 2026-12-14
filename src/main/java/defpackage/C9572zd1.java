package defpackage;

import android.content.ContentValues;

/* JADX INFO: renamed from: zd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9572zd1 extends P63 {
    public static final ContentValues Q = new ContentValues();
    public final C2917am P;

    public C9572zd1(C2917am c2917am) {
        super(c2917am);
        this.P = c2917am;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9572zd1)) {
            return false;
        }
        return this.P.equals(((C9572zd1) obj).P);
    }

    public final int hashCode() {
        return this.P.hashCode();
    }

    public final String toString() {
        return this.P.toString().replaceFirst("MediaStoreOutputOptionsInternal", "MediaStoreOutputOptions");
    }
}
