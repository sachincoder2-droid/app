package defpackage;

import android.media.MediaFormat;

/* JADX INFO: renamed from: pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6929pl implements InterfaceC4611h60 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C6929pl(int i, int i2, String str, int i3, int i4, int i5) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // defpackage.InterfaceC4611h60
    public final int a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC4611h60
    public final MediaFormat b() {
        String str = this.a;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, this.e, this.f);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.d);
        int i = this.b;
        if (i != -1) {
            if (str.equals("audio/mp4a-latm")) {
                mediaFormatCreateAudioFormat.setInteger("aac-profile", i);
            } else {
                mediaFormatCreateAudioFormat.setInteger("profile", i);
            }
        }
        return mediaFormatCreateAudioFormat;
    }

    @Override // defpackage.InterfaceC4611h60
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6929pl)) {
            return false;
        }
        C6929pl c6929pl = (C6929pl) obj;
        return this.a.equals(c6929pl.a) && this.b == c6929pl.b && AbstractC0094Ax.a(this.c, c6929pl.c) && this.d == c6929pl.d && this.e == c6929pl.e && this.f == c6929pl.f;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ AbstractC0094Ax.C(this.c)) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ this.f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioEncoderConfig{mimeType=");
        sb.append(this.a);
        sb.append(", profile=");
        sb.append(this.b);
        sb.append(", inputTimebase=");
        sb.append(AbstractC9355yo2.r(this.c));
        sb.append(", bitrate=");
        sb.append(this.d);
        sb.append(", sampleRate=");
        sb.append(this.e);
        sb.append(", channelCount=");
        return AbstractC3708dj.l(sb, this.f, "}");
    }
}
