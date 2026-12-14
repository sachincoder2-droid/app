package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: Hi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0765Hi2 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaPlayer b;

    public /* synthetic */ C0765Hi2(MediaPlayer mediaPlayer, int i) {
        this.a = i;
        this.b = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                this.b.start();
                break;
        }
    }
}
