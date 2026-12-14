package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: xc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9031xc1 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C9031xc1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.a) {
            case 0:
                C2195Vc1 c2195Vc1 = (C2195Vc1) this.b;
                if (i > 0 && i2 > 0) {
                    c2195Vc1.A.n = i;
                    c2195Vc1.A.o = i2;
                    break;
                }
                break;
            default:
                TK2 tk2 = (TK2) this.b;
                if (i > 0 && i2 > 0) {
                    tk2.j.n = i;
                    tk2.j.o = i2;
                    break;
                }
                break;
        }
    }
}
