package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: Hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0778Hm {
    public String a;
    public Integer b;
    public int c;
    public Size d;
    public Integer e;
    public C0986Jm f;
    public Integer g;
    public Integer h;
    public Integer i;

    public final C0882Im a() {
        String strJ = this.a == null ? " mimeType" : "";
        if (this.b == null) {
            strJ = strJ.concat(" profile");
        }
        if (this.c == 0) {
            strJ = AbstractC3708dj.j(strJ, " inputTimebase");
        }
        if (this.d == null) {
            strJ = AbstractC3708dj.j(strJ, " resolution");
        }
        if (this.e == null) {
            strJ = AbstractC3708dj.j(strJ, " colorFormat");
        }
        if (this.f == null) {
            strJ = AbstractC3708dj.j(strJ, " dataSpace");
        }
        if (this.g == null) {
            strJ = AbstractC3708dj.j(strJ, " frameRate");
        }
        if (this.h == null) {
            strJ = AbstractC3708dj.j(strJ, " IFrameInterval");
        }
        if (this.i == null) {
            strJ = AbstractC3708dj.j(strJ, " bitrate");
        }
        if (strJ.isEmpty()) {
            return new C0882Im(this.a, this.b.intValue(), this.c, this.d, this.e.intValue(), this.f, this.g.intValue(), this.h.intValue(), this.i.intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }
}
