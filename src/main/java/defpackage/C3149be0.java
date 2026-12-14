package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: be0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3149be0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C3149be0(String str, String str2, String str3, String str4) {
        int i = AbstractC5600kn2.a;
        Je3.j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = null;
        this.d = null;
        this.e = str3;
        this.f = null;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3149be0)) {
            return false;
        }
        C3149be0 c3149be0 = (C3149be0) obj;
        return I73.c(this.b, c3149be0.b) && I73.c(this.a, c3149be0.a) && I73.c(this.c, c3149be0.c) && I73.c(this.d, c3149be0.d) && I73.c(this.e, c3149be0.e) && I73.c(this.f, c3149be0.f) && I73.c(this.g, c3149be0.g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        ra0.k(this.b, "applicationId");
        ra0.k(this.a, "apiKey");
        ra0.k(this.c, "databaseUrl");
        ra0.k(this.e, "gcmSenderId");
        ra0.k(this.f, "storageBucket");
        ra0.k(this.g, "projectId");
        return ra0.toString();
    }
}
