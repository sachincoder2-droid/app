package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class ED0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final XI1 d;
    public final String e;
    public final HD0 f;
    public final String g;
    public final long h;
    public final long i;
    public final String j;

    public /* synthetic */ ED0(String str, String str2, boolean z, XI1 xi1, String str3, HD0 hd0, String str4, long j, long j2, int i) {
        this(str, str2, z, xi1, str3, hd0, (i & 64) != 0 ? null : str4, j, j2, (String) null);
    }

    public static ED0 a(ED0 ed0, String str, String str2, boolean z, XI1 xi1, String str3, HD0 hd0, String str4, long j, long j2, String str5, int i) {
        return new ED0((i & 1) != 0 ? ed0.a : str, (i & 2) != 0 ? ed0.b : str2, (i & 4) != 0 ? ed0.c : z, (i & 8) != 0 ? ed0.d : xi1, (i & 16) != 0 ? ed0.e : str3, (i & 32) != 0 ? ed0.f : hd0, (i & 64) != 0 ? ed0.g : str4, (i & 128) != 0 ? ed0.h : j, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? ed0.i : j2, (i & 512) != 0 ? ed0.j : str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ED0)) {
            return false;
        }
        ED0 ed0 = (ED0) obj;
        return AbstractC2894ag3.b(this.a, ed0.a) && AbstractC2894ag3.b(this.b, ed0.b) && this.c == ed0.c && AbstractC2894ag3.b(this.d, ed0.d) && AbstractC2894ag3.b(this.e, ed0.e) && this.f == ed0.f && AbstractC2894ag3.b(this.g, ed0.g) && this.h == ed0.h && this.i == ed0.i && AbstractC2894ag3.b(this.j, ed0.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f.hashCode() + AbstractC9355yo2.d((this.d.hashCode() + AbstractC7055qD2.i((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c)) * 31, this.e, 31)) * 31;
        String str2 = this.g;
        int iB = PU1.b(this.i, PU1.b(this.h, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.j;
        return iB + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Invite(key=");
        sb.append(this.a);
        sb.append(", inviteId=");
        sb.append(this.b);
        sb.append(", outgoing=");
        sb.append(this.c);
        sb.append(", peer=");
        sb.append(this.d);
        sb.append(", game=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", room=");
        sb.append(this.g);
        sb.append(", startedAtMs=");
        sb.append(this.h);
        sb.append(", expiresAtMs=");
        sb.append(this.i);
        sb.append(", failCode=");
        return NK.h(sb, this.j, ")");
    }

    public ED0(String str, String str2, boolean z, XI1 xi1, String str3, HD0 hd0, String str4, long j, long j2, String str5) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = xi1;
        this.e = str3;
        this.f = hd0;
        this.g = str4;
        this.h = j;
        this.i = j2;
        this.j = str5;
    }
}
