package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: kD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5445kD0 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C5445kD0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.a) {
            case 0:
                C6517oD0 c6517oD0 = (C6517oD0) this.b;
                c6517oD0.x = false;
                c6517oD0.y = true;
                if (c6517oD0.n && c6517oD0.k) {
                    c6517oD0.z = true;
                }
                c6517oD0.e();
                break;
            default:
                C5732lI c5732lI = ((C2195Vc1) this.b).p;
                c5732lI.j = false;
                c5732lI.k = false;
                c5732lI.o = true;
                break;
        }
    }
}
