package defpackage;

import android.media.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: lD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5713lD0 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C5713lD0(C6517oD0 c6517oD0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = c6517oD0;
        this.c = interfaceC0035Ai0;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        Object nu1;
        switch (this.a) {
            case 0:
                if (!((C6517oD0) this.b).s) {
                    ((InterfaceC0035Ai0) this.c).a();
                }
                break;
            default:
                C2195Vc1 c2195Vc1 = (C2195Vc1) this.b;
                EnumC3991en enumC3991en = (EnumC3991en) this.c;
                if (mediaPlayer == c2195Vc1.b) {
                    c2195Vc1.e = null;
                    try {
                        mediaPlayer.start();
                        nu1 = UG2.a;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (!(nu1 instanceof NU1)) {
                        c2195Vc1.d = enumC3991en;
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("WALLPAPER playing " + enumC3991en.O + " loops=" + enumC3991en.P);
                    }
                    Throwable thA = OU1.a(nu1);
                    if (thA != null) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC7896tN0.l("WALLPAPER start refused ", enumC3991en.O, ": ", thA.getClass().getSimpleName());
                        c2195Vc1.d = null;
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C5713lD0(C2195Vc1 c2195Vc1, MediaPlayer mediaPlayer, EnumC3991en enumC3991en) {
        this.b = c2195Vc1;
        this.c = enumC3991en;
    }
}
