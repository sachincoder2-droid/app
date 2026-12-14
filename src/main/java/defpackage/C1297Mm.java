package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1297Mm implements InterfaceC9164y60 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final C0670Gl e;
    public final C0878Il f;

    public C1297Mm(int i, int i2, List list, List list2, C0670Gl c0670Gl, C0878Il c0878Il) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.d = list2;
        this.e = c0670Gl;
        if (c0878Il == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f = c0878Il;
    }

    @Override // defpackage.InterfaceC9164y60
    public final int a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC9164y60
    public final List b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC9164y60
    public final List c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC9164y60
    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1297Mm)) {
            return false;
        }
        C1297Mm c1297Mm = (C1297Mm) obj;
        if (this.a == c1297Mm.a && this.b == c1297Mm.b && this.c.equals(c1297Mm.c) && this.d.equals(c1297Mm.d)) {
            C0670Gl c0670Gl = c1297Mm.e;
            C0670Gl c0670Gl2 = this.e;
            if (c0670Gl2 != null ? c0670Gl2.equals(c0670Gl) : c0670Gl == null) {
                if (this.f.equals(c1297Mm.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        C0670Gl c0670Gl = this.e;
        return ((iHashCode ^ (c0670Gl == null ? 0 : c0670Gl.hashCode())) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.c + ", videoProfiles=" + this.d + ", defaultAudioProfile=" + this.e + ", defaultVideoProfile=" + this.f + "}";
    }
}
