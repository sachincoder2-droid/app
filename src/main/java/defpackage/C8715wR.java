package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: wR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8715wR {
    public final String a;
    public final String b;
    public final EnumC4162fR c;
    public final int d;
    public final String e;
    public final List f;
    public final String g;
    public final C7750sp1 h;
    public final String i;
    public final List j;
    public final String k;
    public final String l;

    public C8715wR(String str, String str2, EnumC4162fR enumC4162fR, int i, String str3, List list, String str4, C7750sp1 c7750sp1, String str5, List list2, String str6, int i2) {
        c7750sp1 = (i2 & 128) != 0 ? null : c7750sp1;
        str5 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : str5;
        list2 = (i2 & 512) != 0 ? Q50.O : list2;
        str6 = (i2 & 2048) != 0 ? null : str6;
        this.a = str;
        this.b = str2;
        this.c = enumC4162fR;
        this.d = i;
        this.e = str3;
        this.f = list;
        this.g = str4;
        this.h = c7750sp1;
        this.i = str5;
        this.j = list2;
        this.k = str;
        this.l = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8715wR)) {
            return false;
        }
        C8715wR c8715wR = (C8715wR) obj;
        return AbstractC2894ag3.b(this.a, c8715wR.a) && AbstractC2894ag3.b(this.b, c8715wR.b) && this.c == c8715wR.c && this.d == c8715wR.d && AbstractC2894ag3.b(this.e, c8715wR.e) && AbstractC2894ag3.b(this.f, c8715wR.f) && AbstractC2894ag3.b(this.g, c8715wR.g) && AbstractC2894ag3.b(this.h, c8715wR.h) && AbstractC2894ag3.b(this.i, c8715wR.i) && AbstractC2894ag3.b(this.j, c8715wR.j) && AbstractC2894ag3.b(this.k, c8715wR.k) && AbstractC2894ag3.b(this.l, c8715wR.l);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.e(this.f, AbstractC9355yo2.d(AbstractC0707Gu0.j(this.d, (this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31, 31), this.e, 31), 31), this.g, 31);
        C7750sp1 c7750sp1 = this.h;
        int iHashCode = (iD + (c7750sp1 == null ? 0 : c7750sp1.hashCode())) * 31;
        String str = this.i;
        int iD2 = AbstractC9355yo2.d(AbstractC9355yo2.e(this.j, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), this.k, 31);
        String str2 = this.l;
        return iD2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ConnectorSpec(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", auth=");
        int i = this.d;
        if (i == 1) {
            str = "OAUTH_PKCE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "PASTE_TOKEN";
        } else {
            str = "DEVICE_FLOW";
        }
        sb.append(str);
        sb.append(", tagline=");
        sb.append(this.e);
        sb.append(", abilities=");
        sb.append(this.f);
        sb.append(", permissionNote=");
        sb.append(this.g);
        sb.append(", oauth=");
        sb.append(this.h);
        sb.append(", tokenHelpUrl=");
        sb.append(this.i);
        sb.append(", setupSteps=");
        sb.append(this.j);
        sb.append(", icon=");
        sb.append(this.k);
        sb.append(", freeTierNote=");
        return NK.h(sb, this.l, ")");
    }
}
