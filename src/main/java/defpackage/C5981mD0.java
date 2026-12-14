package defpackage;

import android.media.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: mD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5981mD0 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C5981mD0(int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = i;
        this.c = interfaceC0035Ai0;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                File file = AbstractC3806e6.a;
                StringBuilder sb = new StringBuilder("INTRO sound error res=");
                AbstractC0094Ax.x(sb, i3, " what=", i, " extra=");
                sb.append(i2);
                AbstractC3806e6.c(sb.toString());
                ((InterfaceC0035Ai0) obj).a();
                break;
            default:
                File file2 = AbstractC3806e6.a;
                StringBuilder sb2 = new StringBuilder("ONBOARDING failed ");
                NK.i(i, ((EnumC9374yt1) obj).O, " what=", " extra=", sb2);
                sb2.append(i2);
                AbstractC3806e6.c(sb2.toString());
                if (i3 == C9106xt1.o) {
                    C2544Yl2 c2544Yl2 = C9106xt1.a;
                    C9106xt1.i();
                }
                break;
        }
        return true;
    }

    public /* synthetic */ C5981mD0(EnumC9374yt1 enumC9374yt1, int i) {
        this.c = enumC9374yt1;
        this.b = i;
    }
}
