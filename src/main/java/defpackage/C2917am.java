package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;

/* JADX INFO: renamed from: am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2917am {
    public final long a;
    public final long b;
    public final ContentResolver c;
    public final Uri d;
    public final ContentValues e;

    public C2917am(long j, long j2, ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        this.a = j;
        this.b = j2;
        this.c = contentResolver;
        this.d = uri;
        this.e = contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2917am)) {
            return false;
        }
        C2917am c2917am = (C2917am) obj;
        return this.a == c2917am.a && this.b == c2917am.b && this.c.equals(c2917am.c) && this.d.equals(c2917am.d) && this.e.equals(c2917am.e);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((((((i ^ ((int) ((j2 >>> 32) ^ j2))) * (-721379959)) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "MediaStoreOutputOptionsInternal{fileSizeLimit=" + this.a + ", durationLimitMillis=" + this.b + ", location=null, contentResolver=" + this.c + ", collectionUri=" + this.d + ", contentValues=" + this.e + "}";
    }
}
