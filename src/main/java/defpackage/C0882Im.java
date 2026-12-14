package defpackage;

import android.media.MediaFormat;
import android.util.Size;

/* JADX INFO: renamed from: Im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0882Im implements InterfaceC4611h60 {
    public final String a;
    public final int b;
    public final int c;
    public final Size d;
    public final int e;
    public final C0986Jm f;
    public final int g;
    public final int h;
    public final int i;

    public C0882Im(String str, int i, int i2, Size size, int i3, C0986Jm c0986Jm, int i4, int i5, int i6) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = size;
        this.e = i3;
        this.f = c0986Jm;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    public static C0778Hm d() {
        C0778Hm c0778Hm = new C0778Hm();
        c0778Hm.b = -1;
        c0778Hm.h = 1;
        c0778Hm.e = 2130708361;
        c0778Hm.f = C0986Jm.d;
        return c0778Hm;
    }

    @Override // defpackage.InterfaceC4611h60
    public final int a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC4611h60
    public final MediaFormat b() {
        Size size = this.d;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.a, size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", this.e);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.i);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.g);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.h);
        int i = this.b;
        if (i != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", i);
        }
        C0986Jm c0986Jm = this.f;
        int i2 = c0986Jm.a;
        if (i2 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", i2);
        }
        int i3 = c0986Jm.b;
        if (i3 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", i3);
        }
        int i4 = c0986Jm.c;
        if (i4 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", i4);
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // defpackage.InterfaceC4611h60
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0882Im)) {
            return false;
        }
        C0882Im c0882Im = (C0882Im) obj;
        return this.a.equals(c0882Im.a) && this.b == c0882Im.b && AbstractC0094Ax.a(this.c, c0882Im.c) && this.d.equals(c0882Im.d) && this.e == c0882Im.e && this.f.equals(c0882Im.f) && this.g == c0882Im.g && this.h == c0882Im.h && this.i == c0882Im.i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ AbstractC0094Ax.C(this.c)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderConfig{mimeType=");
        sb.append(this.a);
        sb.append(", profile=");
        sb.append(this.b);
        sb.append(", inputTimebase=");
        sb.append(AbstractC9355yo2.r(this.c));
        sb.append(", resolution=");
        sb.append(this.d);
        sb.append(", colorFormat=");
        sb.append(this.e);
        sb.append(", dataSpace=");
        sb.append(this.f);
        sb.append(", frameRate=");
        sb.append(this.g);
        sb.append(", IFrameInterval=");
        sb.append(this.h);
        sb.append(", bitrate=");
        return AbstractC3708dj.l(sb, this.i, "}");
    }
}
